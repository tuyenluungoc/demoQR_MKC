package com.example.webcvtemplate.service.product;

import com.example.webcvtemplate.entity.Category;
import com.example.webcvtemplate.entity.Product;
import com.example.webcvtemplate.entity.User;
import com.example.webcvtemplate.repository.CategoryRepository;
import com.example.webcvtemplate.repository.ProductRepository;
import com.example.webcvtemplate.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final HttpSession session;


    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public Product createProduct(Product product) {
        // Lấy người dùng từ session
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            throw new EntityNotFoundException("Người dùng chưa đăng nhập");
        }

        // Kiểm tra danh mục sản phẩm (category)
        if (product.getCategory() == null || product.getCategory().getCategoryCode() == null) {
            throw new IllegalArgumentException("Danh mục sản phẩm không hợp lệ");
        }

        Category category = categoryRepository.findByCategoryCode(product.getCategory().getCategoryCode())
                .orElseThrow(() -> new EntityNotFoundException("Danh mục không tồn tại"));
        String productCode = "PRD" + String.format("%04d", (int) (Math.random() * 10000));

        product.setProductCode(productCode);

        // Gán category vào sản phẩm
        product.setCategory(category);

        // Gán thông tin người tạo và cập nhật
        product.setCreatedBy(currentUser);
        product.setUpdatedBy(currentUser);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        // Kiểm tra và đặt các giá trị khác nếu chưa được đặt
        if (product.getPrice() == null) {
            product.setPrice(BigDecimal.ZERO);
        }
        if (product.getQuantity() == null) {
            product.setQuantity(0L);
        }

        System.out.println(product);

        // Lưu sản phẩm
        return productRepository.save(product);
    }



    // Sửa sản phẩm
    public Product updateProduct(String productCode, Product updatedProduct, String updatedByUserCode) {
        Product product = productRepository.findById(productCode)
                .orElseThrow(() -> new EntityNotFoundException("Sản phẩm không tồn tại"));

        User updatedBy = userRepository.findById(updatedByUserCode)
                .orElseThrow(() -> new EntityNotFoundException("Người dùng không tồn tại"));

        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setImage(updatedProduct.getImage());
        product.setPrice(updatedProduct.getPrice());
        product.setQuantity(updatedProduct.getQuantity());
        product.setUnit(updatedProduct.getUnit());
        product.setCategory(updatedProduct.getCategory());
        product.setUpdatedBy(updatedBy);
        product.setUpdatedAt(LocalDateTime.now());

        return productRepository.save(product);
    }


    public void importProductsFromCsv(MultipartFile file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            List<Product> products = new ArrayList<>();
            String line;
            int lineNumber = 0;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }

                String[] columns = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1); // Split CSV properly
                if (columns.length < 8) {
                    System.out.println("Dòng " + lineNumber + " không đủ cột. Số cột: " + columns.length);
                    continue;
                }

                try {
                    String action = columns[0].trim().toLowerCase();
                    String productCode = columns[1].trim();
                    String name = columns[2].trim();
                    String description = columns[3].trim();
                    BigDecimal price = parseBigDecimal(columns[4].trim());
                    Long quantity = parseLongSafe(columns[5].trim());
                    String unit = columns[6].trim();
                    String categoryName = columns[7].trim();

                    // Tìm hoặc tạo mới category
                    Category category = categoryRepository.findByName(categoryName)
                            .orElseGet(() -> {
                                Category newCategory = new Category();
                                newCategory.setName(categoryName);
                                return categoryRepository.save(newCategory);
                            });

                    Product product;
                    if ("update".equals(action)) {
                        // Tìm sản phẩm theo product code nếu là hành động update
                        Optional<Product> existingProduct = productRepository.findByProductCode(productCode);
                        if (existingProduct.isPresent()) {
                            product = existingProduct.get();
                            product.setName(name);
                            product.setDescription(description);
                            product.setPrice(price);
                            product.setQuantity(quantity);
                            product.setUnit(unit);
                            product.setCategory(category);
                        } else {
                            System.out.println("Không tìm thấy sản phẩm với mã: " + productCode + " ở dòng " + lineNumber);
                            continue;
                        }
                    } else {
                        // Tìm sản phẩm trùng theo tiêu chí nếu là hành động add
                        Optional<Product> existingProduct = productRepository.findByNameAndCategoryAndDescriptionAndUnit(
                                name, category, description, unit);

                        if (existingProduct.isPresent()) {
                            product = existingProduct.get();
                            product.setQuantity(product.getQuantity() + quantity);
                        } else {
                            // Tạo sản phẩm mới
                            product = new Product();
                            String generatedProductCode = "PRD" + String.format("%04d", (int) (Math.random() * 10000));
                            product.setProductCode(generatedProductCode);
                            product.setName(name);
                            product.setDescription(description);
                            product.setPrice(price);
                            product.setQuantity(quantity);
                            product.setUnit(unit);
                            product.setCategory(category);
                        }
                    }

                    products.add(product);
                } catch (Exception e) {
                    System.out.println("Lỗi xử lý dòng " + lineNumber + ": " + e.getMessage());
                    continue;
                }
            }

            if (!products.isEmpty()) {
                productRepository.saveAll(products);
            }
        }
    }

    // Thêm phương thức này vào ProductRepository


    // Helper method để tạo mã sản phẩm tự động
    private String generateProductCode() {
        return "SP" + System.currentTimeMillis();
    }

    private BigDecimal parseBigDecimal(String value) {
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            System.out.println("Giá trị không hợp lệ cho BigDecimal: " + value);
            return BigDecimal.ZERO;
        }
    }

    private Long parseLongSafe(String value) {
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            System.out.println("Giá trị không hợp lệ cho Long: " + value);
            return 0L;
        }
    }
    // Xóa sản phẩm
    public void deleteProduct(String productCode) {
        if (!productRepository.existsById(productCode)) {
            throw new EntityNotFoundException("Sản phẩm không tồn tại");
        }
        productRepository.deleteById(productCode);
    }

    // Lấy danh sách sản phẩm
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Tìm sản phẩm theo mã
    public Product getProductByCode(String productCode) {
        System.out.println("Received productCode in uploadProductImage: " + productCode);

        return productRepository.findByProductCode(productCode)
                .orElseThrow(() -> new EntityNotFoundException("Sản phẩm không tồn tại"));
    }
}
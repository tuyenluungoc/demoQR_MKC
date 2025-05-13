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
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final HttpSession session;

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
        return productRepository.findById(productCode)
                .orElseThrow(() -> new EntityNotFoundException("Sản phẩm không tồn tại"));
    }
}
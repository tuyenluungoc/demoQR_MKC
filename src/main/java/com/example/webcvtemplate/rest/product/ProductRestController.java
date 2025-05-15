package com.example.webcvtemplate.rest.product;

import com.example.webcvtemplate.entity.Product;
import com.example.webcvtemplate.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductRestController {
    private final ProductService productService;

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{productCode}")
    public ResponseEntity<Product> getProductByCode(@PathVariable String productCode) {
        return ResponseEntity.ok(productService.getProductByCode(productCode));
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.createProduct(product));
    }


    @PutMapping("/{productCode}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable String productCode,
            @RequestBody Product updatedProduct,
            @RequestParam String updatedByUserCode) {
        return ResponseEntity.ok(productService.updateProduct(productCode, updatedProduct, updatedByUserCode));
    }

    @DeleteMapping("/delete/{productCode}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String productCode) {
        productService.deleteProduct(productCode);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/upload-image")
    @ResponseBody
    public ResponseEntity<String> uploadProductImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("productCode") String productCode) {
        System.out.println("Received productCode in uploadProductImage: " + productCode);
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("File không được để trống.");
            }

            // Định nghĩa thư mục lưu ảnh
            String uploadDir = "src/main/resources/static/img/products/";
            String fileName = productCode + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(uploadDir + fileName);

            // Tạo thư mục nếu chưa có
            Files.createDirectories(filePath.getParent());
            Files.write(filePath, file.getBytes());

            // Cập nhật đường dẫn ảnh trong database
            Product product = productService.getProductByCode(productCode);
            System.out.println("mã"+ productCode);
            if (product != null) {
                product.setImage("/img/products/" + fileName);
                productService.save(product);
                return ResponseEntity.ok("/img/products/" + fileName);
            }

            return ResponseEntity.badRequest().body("Không tìm thấy sản phẩm.");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Lỗi khi tải ảnh.");
        }
    }

}


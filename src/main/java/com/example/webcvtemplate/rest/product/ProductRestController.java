package com.example.webcvtemplate.rest.product;

import com.example.webcvtemplate.entity.Product;
import com.example.webcvtemplate.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @DeleteMapping("/{productCode}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String productCode) {
        productService.deleteProduct(productCode);
        return ResponseEntity.noContent().build();
    }
}


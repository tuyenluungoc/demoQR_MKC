package com.example.webcvtemplate.rest.product;

import com.example.webcvtemplate.entity.Category;
import com.example.webcvtemplate.service.product.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryRestController {
    private final CategoryService categoryService;

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{categoryCode}")
    public ResponseEntity<Category> getCategoryByCode(@PathVariable String categoryCode) {
        return ResponseEntity.ok(categoryService.getCategoryByCode(categoryCode));
    }

    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        return ResponseEntity.ok(categoryService.createCategory(category));
    }

    @PutMapping("/{categoryCode}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable String categoryCode,
            @RequestBody Category updatedCategory) {
        return ResponseEntity.ok(categoryService.updateCategory(categoryCode, updatedCategory));
    }

    @DeleteMapping("/{categoryCode}")
    public ResponseEntity<?> deleteCategory(@PathVariable String categoryCode) {
        try {
            categoryService.deleteCategoryAndClearProducts(categoryCode);
            return ResponseEntity.ok("Xóa danh mục thành công và cập nhật sản phẩm liên quan.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Lỗi khi xóa danh mục.");
        }
    }
}

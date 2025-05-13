package com.example.webcvtemplate.rest.product;

import com.example.webcvtemplate.entity.Category;
import com.example.webcvtemplate.service.product.CategoryService;
import lombok.RequiredArgsConstructor;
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
    public ResponseEntity<Void> deleteCategory(@PathVariable String categoryCode) {
        categoryService.deleteCategory(categoryCode);
        return ResponseEntity.noContent().build();
    }
}

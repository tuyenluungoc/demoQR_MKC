package com.example.webcvtemplate.service.product;

import com.example.webcvtemplate.entity.Category;
import com.example.webcvtemplate.repository.CategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {
    private final CategoryRepository categoryRepository;

    // Thêm mới danh mục
    public Category createCategory(Category category) {
        if (category.getCategoryCode() == null || category.getCategoryCode().isEmpty()) {
            category.setCategoryCode("CAT" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        }
        return categoryRepository.save(category);
    }

    // Sửa danh mục
    public Category updateCategory(String categoryCode, Category updatedCategory) {
        Category category = categoryRepository.findById(categoryCode)
                .orElseThrow(() -> new EntityNotFoundException("Danh mục không tồn tại"));

        category.setName(updatedCategory.getName());
        category.setDescription(updatedCategory.getDescription());
        category.setParentCategory(updatedCategory.getParentCategory());

        return categoryRepository.save(category);
    }

    // Xóa danh mục
    public void deleteCategory(String categoryCode) {
        if (!categoryRepository.existsById(categoryCode)) {
            throw new EntityNotFoundException("Danh mục không tồn tại");
        }
        categoryRepository.deleteById(categoryCode);
    }

    // Lấy danh sách danh mục
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Tìm danh mục theo mã
    public Category getCategoryByCode(String categoryCode) {
        return categoryRepository.findById(categoryCode)
                .orElseThrow(() -> new EntityNotFoundException("Danh mục không tồn tại"));
    }
}

package com.example.webcvtemplate.service.product;

import com.example.webcvtemplate.entity.Category;
import com.example.webcvtemplate.repository.CategoryRepository;
import com.example.webcvtemplate.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {
    private final CategoryRepository categoryRepository;
    @Autowired
    private ProductRepository productRepository;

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
        System.out.println("Fetching category with code: " + categoryCode);
        return categoryRepository.findByCategoryCode(categoryCode)
                .orElseThrow(() -> new EntityNotFoundException("Danh mục không tồn tại với mã: " + categoryCode));
    }

    @Transactional
    public void deleteCategoryAndClearProducts(String categoryCode) {
        // Cập nhật tất cả product liên quan, set category thành null
        productRepository.clearCategoryFromProducts(categoryCode);

        // Xóa danh mục
        categoryRepository.deleteById(categoryCode);
    }

}

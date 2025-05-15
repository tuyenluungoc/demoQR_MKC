package com.example.webcvtemplate.repository;

import com.example.webcvtemplate.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, String> {
    Optional<Category> findByName(String name);
    List<Category> findByParentCategory_CategoryCode(String parentCode);
    // Sửa tên phương thức
    Optional<Category> findByCategoryCode(String categoryCode);

}

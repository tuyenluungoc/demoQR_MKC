package com.example.webcvtemplate.repository;

import com.example.webcvtemplate.entity.Category;
import com.example.webcvtemplate.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByCategory_CategoryCode(String categoryCode);
    List<Product> findByCreatedBy_UserCode(String userCode);
    List<Product> findByUpdatedBy_UserCode(String userCode);
    List<Product> findByProductCodeIn(List<String> productCodes);
    Optional<Product> findByName(String name);
    Optional<Product> findByProductCode(String productCode);
    Optional<Product> findByNameAndCategoryAndDescriptionAndUnit(
            String name, Category category, String description, String unit);
    @Modifying
    @Query("UPDATE Product p SET p.category = NULL WHERE p.category.categoryCode = :categoryCode")
    int clearCategoryFromProducts(@Param("categoryCode") String categoryCode);


}

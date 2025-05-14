package com.example.webcvtemplate.repository;

import com.example.webcvtemplate.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByCategory_CategoryCode(String categoryCode);
    List<Product> findByCreatedBy_UserCode(String userCode);
    List<Product> findByUpdatedBy_UserCode(String userCode);
    List<Product> findByProductCodeIn(List<String> productCodes);
}

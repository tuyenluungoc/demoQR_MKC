package com.example.webcvtemplate.repository;

import com.example.webcvtemplate.entity.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, String> {

//    Optional<ShoppingCart> findByUserCodeAndStatusFalse(String userCode);
    Optional<ShoppingCart> findByCustomerCodeAndStatusFalse(String customerCode);


    Optional<ShoppingCart> findByCustomerCode(String customerCode);
}

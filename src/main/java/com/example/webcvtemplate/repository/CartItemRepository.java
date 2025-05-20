package com.example.webcvtemplate.repository;

import com.example.webcvtemplate.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, String> {
    // Có thể thêm các query lấy cart items theo giỏ hàng



    Optional<CartItem> findByShoppingCart_CartCodeAndProduct_ProductCode(String cartCode, String productCode);
    List<CartItem> findByShoppingCart_CartCode(String cartCode);
    int countByShoppingCart_CartCode(String cartCode);
}

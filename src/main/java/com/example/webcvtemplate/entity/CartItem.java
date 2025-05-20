package com.example.webcvtemplate.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "cart_item")
public class CartItem {
    @Id
    @Column(name = "cart_item_code", nullable = false)
    private String cartItemCode;

    @Column(name = "quantity", nullable = false)
    private Integer quantity = 0;

    @ManyToOne
    @JoinColumn(name = "cart_code")
    private ShoppingCart shoppingCart; // Cho phép null

    @ManyToOne
    @JoinColumn(name = "product_code")
    private Product product; // Cho phép null
}

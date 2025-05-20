package com.example.webcvtemplate.service;

import com.example.webcvtemplate.entity.CartItem;
import com.example.webcvtemplate.entity.Product;
import com.example.webcvtemplate.entity.ShoppingCart;
import com.example.webcvtemplate.repository.CartItemRepository;
import com.example.webcvtemplate.repository.ProductRepository;
import com.example.webcvtemplate.repository.ShoppingCartRepository;
import com.example.webcvtemplate.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ShoppingCartService {
    @Autowired
    private ShoppingCartRepository shoppingCartRepository;

    @Autowired
    private ProductService productService;

    @Transactional
    public CartItem addProductToCart(String customerCode, String productCode, int quantity) {
        ShoppingCart cart = shoppingCartRepository.findByCustomerCodeAndStatusFalse(customerCode)
                .orElseGet(() -> createNewCart(customerCode));

        // Đảm bảo danh sách cartItems luôn được khởi tạo
        if (cart.getCartItems() == null) {
            cart.setCartItems(new ArrayList<>());
        }

        Product product = productService.getProductByCode(productCode);

        // Tìm CartItem trong giỏ hàng
        CartItem cartItem = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getProductCode().equals(productCode))
                .findFirst()
                .orElseGet(() -> createNewCartItem(cart, product));

        // Cập nhật số lượng
        cartItem.setQuantity(cartItem.getQuantity() + quantity);

        // Nếu cartItem mới, thêm vào giỏ hàng
        if (!cart.getCartItems().contains(cartItem)) {
            cart.getCartItems().add(cartItem);
        }

        // Cập nhật tổng giá
        updateCartTotalPrice(cart);
        shoppingCartRepository.save(cart);

        return cartItem;
    }

    // Phương thức tạo giỏ hàng mới
    private ShoppingCart createNewCart(String customerCode) {
        ShoppingCart cart = new ShoppingCart();
        cart.setCartCode("GH" + UUID.randomUUID().toString().substring(0, 8));
        cart.setCustomerCode(customerCode);
        cart.setCartItems(new ArrayList<>()); // Đảm bảo danh sách được khởi tạo
        cart.setTotalPrice(0L);
        return shoppingCartRepository.save(cart);
    }

    // Phương thức tạo CartItem mới
    private CartItem createNewCartItem(ShoppingCart cart, Product product) {
        CartItem cartItem = new CartItem();
        cartItem.setCartItemCode(UUID.randomUUID().toString());
        cartItem.setQuantity(0);
        cartItem.setProduct(product);
        cartItem.setShoppingCart(cart);
        return cartItem;
    }

    // Phương thức cập nhật tổng giá của giỏ hàng
    private void updateCartTotalPrice(ShoppingCart cart) {
        long totalPrice = cart.getCartItems().stream()
                .mapToLong(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())).longValue())
                .sum();
        cart.setTotalPrice(totalPrice);
    }
}

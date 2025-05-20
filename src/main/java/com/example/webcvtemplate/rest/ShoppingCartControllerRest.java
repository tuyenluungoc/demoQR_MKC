package com.example.webcvtemplate.rest;

import com.example.webcvtemplate.entity.CartItem;
import com.example.webcvtemplate.entity.Product;
import com.example.webcvtemplate.entity.ShoppingCart;
import com.example.webcvtemplate.service.ShoppingCartService;
import com.example.webcvtemplate.service.product.ProductService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class ShoppingCartControllerRest {
    @Autowired
    private ShoppingCartService shoppingCartService;

    @PostMapping("/add")
    public String addToCart(@RequestParam String productCode,
                            @RequestParam int quantity,
                            HttpServletRequest request,
                            HttpServletResponse response) {
        // Lấy cartCode từ Cookie
        String cartCode = getCartCodeFromCookie(request);
        CartItem cartItem = shoppingCartService.addProductToCart(cartCode, productCode, quantity);

        // Lưu cartCode vào Cookie nếu là giỏ hàng mới
        if (cartCode == null || cartCode.isEmpty()) {
            Cookie cookie = new Cookie("cartCode", cartItem.getShoppingCart().getCartCode());
            cookie.setPath("/");
            cookie.setMaxAge(60 * 60 * 24 * 7); // 7 ngày
            response.addCookie(cookie);
        }

        return "Đã thêm sản phẩm '" + cartItem.getProduct().getName() + "' vào giỏ hàng!";
    }

    private String getCartCodeFromCookie(HttpServletRequest request) {
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if (cookie.getName().equals("cartCode")) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }
}


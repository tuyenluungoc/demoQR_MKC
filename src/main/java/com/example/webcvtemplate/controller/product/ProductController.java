package com.example.webcvtemplate.controller.product;

import com.example.webcvtemplate.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class ProductController {
    private final ProductService productService;

    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "admin/product/ProductView"; // Trả về trang view danh sách sản phẩm
    }

    @GetMapping("/products/new")
    public String createProductForm() {
        return "admin/product/ProductCreate"; // Trả về trang view tạo mới sản phẩm
    }

    @GetMapping("/products/edit/{productCode}")
    public String editProductForm(Model model, @PathVariable String productCode) {
        model.addAttribute("product", productService.getProductByCode(productCode));
        return "product/edit"; // Trả về trang view sửa sản phẩm
    }
}

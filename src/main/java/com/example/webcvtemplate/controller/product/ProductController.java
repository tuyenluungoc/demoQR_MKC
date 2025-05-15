package com.example.webcvtemplate.controller.product;

import com.example.webcvtemplate.service.product.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;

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

    @PostMapping("/upload-csv")
    public String uploadCsv(@RequestParam("file") MultipartFile file, RedirectAttributes redirectAttributes) {
        try {
            productService.importProductsFromCsv(file);
            redirectAttributes.addFlashAttribute("successMessage", "Tải lên và xử lý file CSV thành công.");
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi khi xử lý file CSV: " + e.getMessage());
        }
        return "redirect:/admin/products";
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

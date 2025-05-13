package com.example.webcvtemplate.controller.product;

import com.example.webcvtemplate.service.product.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/product/category/CategoryView"; // Trả về trang view danh sách danh mục
    }

    @GetMapping("/categories/new")
    public String createCategoryForm() {
        return "admin/product/category/CategoryCreate"; // Trả về trang view tạo mới danh mục
    }

    @GetMapping("/categories/edit/{categoryCode}")
    public String editCategoryForm(Model model, String categoryCode) {
        model.addAttribute("category", categoryService.getCategoryByCode(categoryCode));
        return "category/edit"; // Trả về trang view sửa danh mục
    }
}

package com.example.webcvtemplate.controller.product;

import com.example.webcvtemplate.entity.Category;
import com.example.webcvtemplate.service.product.CategoryService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/product/category/CategoryView";
    }

    @GetMapping("/categories/new")
    public String showCreateForm(Model model) {
        model.addAttribute("category", new Category());
        return "admin/product/category/CategoryCreate";
    }

    @GetMapping("/categories/edit/{categoryCode}")
    public String showEditForm(@PathVariable String categoryCode, Model model) {
        try {
            Category category = categoryService.getCategoryByCode(categoryCode);
            model.addAttribute("category", category);
            return "admin/product/category/edit";
        } catch (EntityNotFoundException e) {
            return "redirect:/admin/categories?error=not_found";
        }
    }
}
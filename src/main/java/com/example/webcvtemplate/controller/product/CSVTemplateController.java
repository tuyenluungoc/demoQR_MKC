package com.example.webcvtemplate.controller.product;

import com.example.webcvtemplate.entity.Product;
import com.example.webcvtemplate.repository.ProductRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class CSVTemplateController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/download-csv")
    public void downloadCsv(HttpServletResponse response,
                            @RequestParam(required = false) String productCodes) throws IOException {
        response.setContentType("text/csv;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=products.csv");

        List<Product> products = new ArrayList<>();

        if (productCodes != null && !productCodes.trim().isEmpty()) {
            List<String> codes = Arrays.stream(productCodes.split(","))
                    .map(String::trim)
                    .filter(code -> !code.isEmpty()) // Bỏ qua mã rỗng
                    .collect(Collectors.toList());

            if (!codes.isEmpty()) {
                products = productRepository.findByProductCodeIn(codes);
            }
        }

        try (PrintWriter writer = response.getWriter()) {
            writer.println("action,product_code,name,description,price,quantity,unit,category_name");

            if (!products.isEmpty()) {
                for (Product product : products) {
                    writer.printf("update,%s,%s,%s,%s,%d,%s,%s%n",
                            product.getProductCode(),
                            product.getName(),
                            product.getDescription() != null ? product.getDescription().replace(",", " ") : "",
                            product.getPrice(),
                            product.getQuantity(),
                            product.getUnit() != null ? product.getUnit() : "",
                            product.getCategory().getName());
                }
            } else {
                writer.println("No products selected");
            }
        }
    }


    @GetMapping("/download-csv-template")
    public void downloadCsvTemplate(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=product_template.csv");

        try (PrintWriter writer = response.getWriter()) {
            writer.println("action,product_code,name,description,price,quantity,unit,category_name");
            writer.println("add,,Sample Product,Sample description,100.00,10,pcs,Sample Category");
        }
    }
}
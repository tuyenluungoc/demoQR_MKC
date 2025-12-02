package com.example.webcvtemplate.controller;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@AllArgsConstructor
public class webController {
    private final HttpSession session;



    @GetMapping("/")
    public String index(Model model) {

        return "web/index";
    }

@GetMapping("/don-hang")
    public String donHang(Model model){
        return "web/giaodien/donhang";
}
    @GetMapping("/lien-he")
    public String lienHe(Model model){
        return "web/giaodien/lienhe";
    }

}

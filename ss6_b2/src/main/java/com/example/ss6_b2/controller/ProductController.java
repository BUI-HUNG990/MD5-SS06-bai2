package com.example.ss6_b2.controller;

import com.example.ss6_b2.model.Product;
import com.example.ss6_b2.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping(value = {"/", "/product"})
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public String showProducts(Model model) {
        List<Product> list = productService.getAllProducts();
        model.addAttribute("products", list);
        return "product";
    }
}


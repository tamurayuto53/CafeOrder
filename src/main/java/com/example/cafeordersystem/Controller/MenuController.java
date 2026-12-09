package com.example.cafeordersystem.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.cafeordersystem.service.ProductService;
import com.example.cafeordersystem.type.ProductCategory;

@Controller
public class MenuController {

    private final ProductService productService;

    public MenuController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/menu")
    public String menu(Model model) {

        model.addAttribute("drinks",
                productService.getActiveProductsByCategory(ProductCategory.DRINK));

        model.addAttribute("foods",
                productService.getActiveProductsByCategory(ProductCategory.FOOD));

        model.addAttribute("activeProductCount",
                productService.getActiveProductCount());

        return "menu";
    }
}
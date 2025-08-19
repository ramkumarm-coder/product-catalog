package com.rk.product_catelog.webcontroller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductWebController {

    @GetMapping("/add")
    public String addProduct(){
        return "AddProduct";
    }

    @GetMapping("/display")
    public String displayProducts(){
        return "DisplayProducts";
    }
}

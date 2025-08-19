package com.rk.product_catelog.controller;

import com.rk.product_catelog.dto.AddProductRequest;
import com.rk.product_catelog.entity.Products;
import com.rk.product_catelog.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("/api")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Products addProduct(@RequestBody AddProductRequest dto) {
        Products p = new Products();
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setCategory(dto.getCategory());
        return service.addProduct(p);
    }
    @GetMapping("/display-all")
    public List<Products> displayProducts() {
        return service.viewAllProducts();
    }
}

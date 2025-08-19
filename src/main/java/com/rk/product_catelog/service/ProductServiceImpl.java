package com.rk.product_catelog.service;

import com.rk.product_catelog.entity.Products;
import com.rk.product_catelog.repository.ProductsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductsRepository repository;

    public ProductServiceImpl(ProductsRepository repository) {
        this.repository = repository;
    }

    public Products addProduct(Products product){
       return repository.save(product);
    }
    public List<Products> viewAllProducts(){
        return repository.findAll();
    }
}

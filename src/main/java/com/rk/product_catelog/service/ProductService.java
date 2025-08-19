package com.rk.product_catelog.service;

import com.rk.product_catelog.entity.Products;

import java.util.List;

public interface ProductService {

    Products addProduct(Products product);
    List<Products> viewAllProducts();
}

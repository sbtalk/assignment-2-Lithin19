package com.demo.exam.Assignment_2.service;



import com.demo.exam.Assignment_2.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Product getProductById(Long id);

    Product addProduct(Product product);

    List<Product> findByCategory(String category);

    List<Product> findByPriceLessThan(Double price);
}
package com.seguridad.springsecuritydemo.service;

import com.seguridad.springsecuritydemo.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    List<Product> search(String keyword);
    Product save(Product product);
    void deleteById(Long id);
    List<Product> findByCategoryId(Long categoryId);
}

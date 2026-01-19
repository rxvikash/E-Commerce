package com.project.ecommerce.E_Commerce.service;

import com.project.ecommerce.E_Commerce.entity.Products;
import com.project.ecommerce.E_Commerce.repositery.ProductRepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
  ProductRepositery repo;

    //Find all product
    public List<Products> findall() {

        return repo.findAll();
    }

    // Find by Product Id
    public Optional<Products> findById(int id) {
        
return repo.findById(id);
    }

    public Optional<Products> findbyName(String itemName) {

        return repo.findByitemName(itemName);
    }

    public List<Products> findByitemNameContainingIgnoreCase(String itemName) {

        return repo.findByitemNameContainingIgnoreCase(itemName);
    }

    public void add(Products products) {
        repo.save(products);
    }
}

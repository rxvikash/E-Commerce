package com.project.ecommerce.E_Commerce.service;

import com.project.ecommerce.E_Commerce.entity.Products;
import com.project.ecommerce.E_Commerce.repositery.ProductRepositery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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

    public Products addproduct(Products products, MultipartFile image) throws IOException {

        products.setImageName(image.getOriginalFilename());
        products.setImageType(image.getContentType());
        products.setImage(image.getBytes());
        return repo.save(products);
    }

    public void deleteById(Integer id) {
        repo.deleteById(id);
    }
}

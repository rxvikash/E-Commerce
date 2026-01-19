package com.project.ecommerce.E_Commerce.repositery;

import com.project.ecommerce.E_Commerce.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface ProductRepositery extends JpaRepository<Products, Integer> {

    Optional<Products> findByitemName(String name);


    List<Products> findByitemNameContainingIgnoreCase(String itemName);


}

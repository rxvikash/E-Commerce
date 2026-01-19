package com.project.ecommerce.E_Commerce.controller;

import com.project.ecommerce.E_Commerce.entity.Products;
import com.project.ecommerce.E_Commerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping
    public ResponseEntity<List<Products>> findallproduct(){
        List<Products> products = service.findall();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Products> findById(@PathVariable int id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());

    }


    @GetMapping("/{name}")
    public ResponseEntity<Products> findbyName(@PathVariable("name") String itemName) {

        return service.findbyName(itemName).map(ResponseEntity::ok).orElseGet(() ->
                ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Products>> findbyname(@RequestParam("name") String itemName) {

       List<Products> products= service.findByitemNameContainingIgnoreCase(itemName);

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        }

        return ResponseEntity.ok(products); // 200
    }


    @PostMapping("/add")
    public ResponseEntity<Products> addproduct(
            @RequestBody Products products
    ){
        if(products.getItemName()==null|| products.getItemName().isEmpty()){
            return ResponseEntity.badRequest().build();
        }

        service.add(products);
        return ResponseEntity.ok().build();
    }
}

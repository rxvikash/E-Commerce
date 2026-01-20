package com.project.ecommerce.E_Commerce.controller;

import com.project.ecommerce.E_Commerce.entity.Products;
import com.project.ecommerce.E_Commerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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


    @GetMapping("/name/{name}")
    public ResponseEntity<Products> findbyName(@PathVariable("name") String itemName) {

        return service.findbyName(itemName).map(ResponseEntity::ok).orElseGet(() ->
                ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Products>> findbyname(@RequestParam("name") String itemName) {

       List<Products> products= service.findByitemNameContainingIgnoreCase(itemName);

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(products);
    }


//    @PostMapping("/add")
//    public ResponseEntity<Products> addproduct(
//            @RequestBody Products products
//    ){
//        if(products.getItemName()==null|| products.getItemName().isEmpty()){
//            return ResponseEntity.badRequest().build();
//        }
//
//        service.add(products);
//        return ResponseEntity.ok().build();
//    }

    @PostMapping("/add")
    public ResponseEntity<?> addOrUpdateproductwithimage(
            @RequestPart Products products,
            @RequestPart MultipartFile image
    ){
        Products savedproduct = null;
        try {
            savedproduct = service.addproduct(products,image);
            return new ResponseEntity<>(savedproduct,HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }



        }
    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable Integer id) {

        Products product = service.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getImage() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(product.getImageType()))
                .body(product.getImage());
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<Products> deletebyid(@PathVariable Integer id) {

        Optional<Products> products = service.findById(id);
        if (products.isPresent()) {
            service.deleteById(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else  {
            return ResponseEntity.notFound().build();
        }
    }



}

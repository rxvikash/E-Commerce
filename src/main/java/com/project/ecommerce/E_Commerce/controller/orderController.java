package com.project.ecommerce.E_Commerce.controller;

import com.project.ecommerce.E_Commerce.entity.Order;
import com.project.ecommerce.E_Commerce.entity.OrderItem;
import com.project.ecommerce.E_Commerce.repositery.OrderRepositery;
import com.project.ecommerce.E_Commerce.repositery.ProductRepositery;
import com.project.ecommerce.E_Commerce.service.orderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class orderController {

    @Autowired
    OrderRepositery orderRepositery;
    @Autowired
    ProductRepositery productRepositery;

    @Autowired
    orderService orderService;

@GetMapping("/history")
public ResponseEntity<List<Order>> getAll(){
    List<Order> orders=orderRepositery.findAll();
    return ResponseEntity.ok().body(orders);
}

@PostMapping("/placeorder")
public ResponseEntity<Order> placeOrder(@RequestBody List<OrderItem> items){
    Order newOrder = orderService.placeOrder(items);
    return new ResponseEntity <>(newOrder, HttpStatus.CREATED);
}


}

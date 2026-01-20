package com.project.ecommerce.E_Commerce.service;
import com.project.ecommerce.E_Commerce.entity.Order;
import com.project.ecommerce.E_Commerce.entity.OrderItem;
import com.project.ecommerce.E_Commerce.entity.Products;
import com.project.ecommerce.E_Commerce.repositery.OrderRepositery;
import com.project.ecommerce.E_Commerce.repositery.ProductRepositery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class orderService {

    @Autowired
    OrderRepositery orepo;
    @Autowired
    ProductRepositery preop;

    @Transactional
    public Order placeOrder(List<OrderItem> items) {
        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PLACED");
        order.setOrderItems(items);

        double total = 0;


        for (OrderItem item : items) {
            Products products = preop.findById(item.getProductId()).
                    orElseThrow(() -> new RuntimeException("product not found"));

            if (products.getStock() < item.getQuantity()) {
                throw new RuntimeException("product not enough" + products.getStock());
            }


            products.setStock(products.getStock() - item.getQuantity());
            preop.save(products);

            total += item.getPrice() * item.getQuantity();

        }

        order.setTotalAmount(total);
        return orepo.save(order);


    }

    public List<Order> getAllOrders() {
        return orepo.findAll();
    }
}
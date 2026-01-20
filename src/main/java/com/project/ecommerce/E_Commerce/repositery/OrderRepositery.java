package com.project.ecommerce.E_Commerce.repositery;


import com.project.ecommerce.E_Commerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepositery extends JpaRepository<Order,Integer> {
}

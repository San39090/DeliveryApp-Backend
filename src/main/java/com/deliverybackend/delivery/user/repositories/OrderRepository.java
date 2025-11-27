package com.deliverybackend.delivery.user.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deliverybackend.delivery.user.entities.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    
}

package com.deliverybackend.delivery.admin.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deliverybackend.delivery.admin.entities.OrderStatus;

public interface OrderStatusRepository extends JpaRepository<OrderStatus,Long> {
    
}

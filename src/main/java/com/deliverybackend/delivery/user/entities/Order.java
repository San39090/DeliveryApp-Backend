package com.deliverybackend.delivery.user.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table (name = "orders_details")
public class Order {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String imageUrl;
    private Integer quantity;
    private String category;
    private String orderId;
    private Double price;
    private LocalDateTime orderPlacedTime;
    private String orderStatus;
    private LocalDateTime modifiedAt;
    private String reason;

    @ManyToOne
    @JoinColumn(name = "user_order_id")
    private User login;
}

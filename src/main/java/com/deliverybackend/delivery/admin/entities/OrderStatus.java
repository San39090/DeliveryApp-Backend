package com.deliverybackend.delivery.admin.entities;

import java.time.LocalDateTime;

import com.deliverybackend.delivery.user.entities.Login;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "order_details")
public class OrderStatus {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinColumn (name = "item_id")
    private Items items;

    @ManyToMany
    @JoinColumn(name = "user_id")
    private Login login;

    private String orderStatus;

    private LocalDateTime time;
}

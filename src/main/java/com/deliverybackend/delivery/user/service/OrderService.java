package com.deliverybackend.delivery.user.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.user.dto.DisplayOrderDto;
import com.deliverybackend.delivery.user.dto.PlaceOrderRequestDto;
import com.deliverybackend.delivery.user.dto.PlaceOrderResponseDto;
import com.deliverybackend.delivery.user.entities.Order;
import com.deliverybackend.delivery.user.entities.User;
import com.deliverybackend.delivery.user.repositories.OrderRepository;
import com.deliverybackend.delivery.user.repositories.UserRepository;

@Service
public class OrderService {

    @Autowired 
    OrderRepository orderRepository;

    @Autowired
    UserRepository userRepository;
    
    public PlaceOrderResponseDto placeOrder(List<PlaceOrderRequestDto> request){
        PlaceOrderResponseDto response = new PlaceOrderResponseDto();
        List<Order> orders = new ArrayList<>();

        for(PlaceOrderRequestDto orderRequest:request){
            Order order = new Order();
            order.setName(orderRequest.getName());
            order.setPrice(orderRequest.getPrice());
            order.setOrderPlacedTime(LocalDateTime.now());
            order.setQuantity(orderRequest.getQuantity());
            order.setOrderStatus("Placed");
            order.setImageUrl(orderRequest.getImageUrl());
            order.setCategory(orderRequest.getCategory());
            User user = userRepository.findById(orderRequest.getUserId()).orElseThrow(()->new CustomException("User Not Found","User does not exist"));
            order.setLogin(user);
            orders.add(order);
        }

        orderRepository.saveAll(orders);
        response.setMessage("Order Placed Successfully");

        return response;
    }

    public List<DisplayOrderDto> listUserOrders(Long id){
        User user = userRepository.findById(id).orElseThrow(()->new CustomException("User Not Found","User does not exist"));
        List<Order> orders = orderRepository.findByUserId(id);
        List<DisplayOrderDto> displayOrders = new ArrayList<>();
        for(Order order: orders){
            DisplayOrderDto displayOrder = new DisplayOrderDto();
            displayOrder.setName(order.getName());
            displayOrder.setPrice(order.getPrice());
            displayOrder.setQuantity(order.getQuantity());
            displayOrder.setImageUrl(order.getImageUrl());
            displayOrder.setCategory(order.getCategory());
            displayOrders.add(displayOrder);
        }
        return displayOrders;
    }

}

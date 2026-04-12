package com.deliverybackend.delivery.user.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.entities.Items;
import com.deliverybackend.delivery.admin.repositories.ItemsRepository;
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

    @Autowired
    ItemsRepository itemsRepository;
    
    public PlaceOrderResponseDto placeOrder(List<PlaceOrderRequestDto> request){
        PlaceOrderResponseDto response = new PlaceOrderResponseDto();
        List<Order> orders = new ArrayList<>();
        String generateOrderId = generateOrderId();
        List<Items> itemsList = new ArrayList<>();
        for(PlaceOrderRequestDto orderRequest:request){
            Items item = itemsRepository.findById(orderRequest.getId()).orElseThrow(()->new CustomException("Item Not Found","Item does not exist"));
            String status = "Order Placed";
            if(item.getQuantity() < orderRequest.getQuantity()){
                status = "Order Cancelled";
            }
            else{
                item.setQuantity(item.getQuantity() - orderRequest.getQuantity());
                itemsList.add(item);
            }
            Order order = new Order();
            order.setName(orderRequest.getName());
            order.setPrice(orderRequest.getPrice());
            order.setOrderPlacedTime(LocalDateTime.now());
            order.setQuantity(orderRequest.getQuantity());
            order.setOrderStatus(status);
            if(status.equals("Order Cancelled")){
                order.setReason("Out Of stock");
            }
            order.setImageUrl(orderRequest.getImageUrl());
            order.setCategory(orderRequest.getCategory());
            order.setOrderId(generateOrderId);
            User user = userRepository.findById(orderRequest.getUserId()).orElseThrow(()->new CustomException("User Not Found","User does not exist"));
            order.setLogin(user);
            orders.add(order);
        }
        itemsRepository.saveAll(itemsList);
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
            displayOrder.setStatus(order.getOrderStatus());
            displayOrder.setOrderPlacedTime(order.getOrderPlacedTime());
            displayOrder.setOrderId(order.getOrderId());
            displayOrder.setPrice(order.getPrice());
            displayOrder.setQuantity(order.getQuantity());
            displayOrder.setImageUrl(order.getImageUrl());
            displayOrder.setCategory(order.getCategory());
            displayOrders.add(displayOrder);
        }
        return displayOrders;
    }

    //Helpers
    private String generateOrderId(){
        String orderId = "DNA";
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        for(int i=0;i<5;i++){
            int index = (int)(Math.random()*characters.length());
            orderId += characters.charAt(index);
        }
        return orderId;
    }

}

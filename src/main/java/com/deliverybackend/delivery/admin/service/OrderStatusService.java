package com.deliverybackend.delivery.admin.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.OrderRequestDto;
import com.deliverybackend.delivery.admin.dto.OrderStatusReponseDto;
import com.deliverybackend.delivery.admin.entities.OrderStatus;
import com.deliverybackend.delivery.admin.repositories.OrderStatusRepository;
import com.deliverybackend.delivery.common.CustomException;

@Service
public class OrderStatusService {

    @Autowired
    OrderStatusRepository orderStatusRepository;

    public void save(OrderRequestDto request){
        OrderStatus orderStatus = new OrderStatus();
        orderStatus.setTime(LocalDateTime.now());
        orderStatus.setOrderStatus("Order Placed");
        orderStatus.getItems().setCategory(request.getProductCategory());
        orderStatus.getItems().setDescription(request.getDescription());
        orderStatus.getItems().setName(request.getProductName());
        orderStatus.getItems().setPrice(request.getPrice());
        orderStatus.getItems().setQuantity(request.getProductQuantity());
        orderStatus.getLogin().setEmail(request.getEmail());
        orderStatus.getLogin().setName(request.getName());
        orderStatus.getLogin().setPhoneNumber(request.getPhoneNumber());
        orderStatusRepository.save(orderStatus);
    }
    
    public void update(String status,Long id){
        OrderStatus orderStatus = orderStatusRepository.findById(id).orElseThrow(()->new CustomException("Not found", "order not present"));
        orderStatus.setOrderStatus(status);
        orderStatusRepository.save(orderStatus);
    }

    public List<OrderStatusReponseDto> allItems(){
        List<OrderStatus> lists = orderStatusRepository.findAll();
        List<OrderStatusReponseDto> response = new ArrayList<>();
        for(OrderStatus list:lists){
            OrderStatusReponseDto dto = new OrderStatusReponseDto();
            dto.setEmail(list.getLogin().getEmail());
            dto.setId(list.getId());
            dto.setName(list.getLogin().getName());
            dto.setOrderStatus(list.getOrderStatus());
            dto.setPhoneNumber(list.getLogin().getPhoneNumber());
            dto.setPrice(list.getItems().getPrice());
            dto.setProductDescription(list.getItems().getDescription());
            dto.setProductName(list.getItems().getName());
            dto.setQuantity(list.getItems().getQuantity());
            dto.setTime(list.getTime());
            dto.setCategory(list.getItems().getCategory());
            response.add(dto);
        }
        return response;
    }
}

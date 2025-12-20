package com.deliverybackend.delivery.user.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.entities.Items;
import com.deliverybackend.delivery.admin.repositories.ItemsRepository;
import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.user.dto.DashboardResponseDto;
import com.deliverybackend.delivery.user.dto.OrderRequestDto;
import com.deliverybackend.delivery.user.entities.Order;
import com.deliverybackend.delivery.user.entities.User;
import com.deliverybackend.delivery.user.repositories.OrderRepository;
import com.deliverybackend.delivery.user.repositories.UserRepository;

@Service
public class ProductService {

    @Autowired
    ItemsRepository itemsRepository;

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    UserRepository logRepository;
    
    public List<DashboardResponseDto> getDashboard(){
        List<DashboardResponseDto> response = new ArrayList<>();
        List<Items> dtos = itemsRepository.getItems();
        for(Items dto:dtos){
            DashboardResponseDto item = new DashboardResponseDto();
            item.setCategory(dto.getCategory());
            item.setDescription(dto.getDescription());
            item.setName(dto.getName());
            item.setPrice(dto.getPrice());
            item.setId(dto.getId());
            item.setPhoto(dto.getPhoto());
            item.setQuantity(dto.getQuantity());
            item.setDiscount(dto.getDiscount());
            response.add(item);
        }
        return response;
    }

    public void saveItem(List<OrderRequestDto> requests){
        for(OrderRequestDto request:requests){
            Order order = new Order();
            order.setOrderPlacedTime(LocalDateTime.now());
            order.setPrice(request.getPrice());
            order.setQuantity(request.getQuantity());
            order.setName(request.getName());
            order.setOrderStatus("Order Placed");
            User user = logRepository.findById(request.getUserId()).orElseThrow(()->new CustomException("Not found", "User not found"));
            order.setLogin(user);
            orderRepository.save(order);
        }
    }
}

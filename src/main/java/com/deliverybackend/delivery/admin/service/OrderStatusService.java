package com.deliverybackend.delivery.admin.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.OrderStatusReponseDto;
import com.deliverybackend.delivery.admin.dto.OrderUpdateRequestDto;
import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.user.entities.Order;
import com.deliverybackend.delivery.user.repositories.OrderRepository;
import com.deliverybackend.delivery.user.repositories.UserRepository;

@Service
public class OrderStatusService {

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    UserRepository loginRepository;

    public void update(OrderUpdateRequestDto request, Long id) {
        Order orderStatus = orderRepository.findBySingleId(id)
                .orElseThrow(() -> new CustomException("Not found", "order not present"));
        orderStatus.setOrderStatus(request.getStatus());
        orderRepository.save(orderStatus);
    }

    public List<OrderStatusReponseDto> pendingItems() {
        Optional<List<Order>> listsOptional = orderRepository.pendingOrders();
        List<OrderStatusReponseDto> response = new ArrayList<>();
        if (listsOptional.isPresent()) {
            List<Order> lists = listsOptional.get();
            for (Order list : lists) {
                OrderStatusReponseDto dto = new OrderStatusReponseDto();
                dto.setEmail(list.getLogin().getEmail());
                dto.setId(list.getId());
                dto.setProductName(list.getName());
                dto.setName(list.getLogin().getName());
                dto.setOrderStatus(list.getOrderStatus());
                dto.setPhoneNumber(list.getLogin().getPhoneNumber());
                dto.setPrice(list.getPrice());
                dto.setQuantity(list.getQuantity());
                dto.setAddress(list.getLogin().getAddress());
                dto.setTime(list.getOrderPlacedTime());
                response.add(dto);
            }
        }
        return response;
    }

    public List<OrderStatusReponseDto> completedOrders() {
        List<OrderStatusReponseDto> response = new ArrayList<>();
        Optional<List<Order>> doneOrdersOptional = orderRepository.completedDeliveries();
        if (doneOrdersOptional.isPresent()) {
            List<Order> doneOrders = doneOrdersOptional.get();
            for (Order list : doneOrders) {
                OrderStatusReponseDto dto = new OrderStatusReponseDto();
                dto.setEmail(list.getLogin().getEmail());
                dto.setId(list.getId());
                dto.setProductName(list.getName());
                dto.setName(list.getLogin().getName());
                dto.setOrderStatus(list.getOrderStatus());
                dto.setPhoneNumber(list.getLogin().getPhoneNumber());
                dto.setPrice(list.getPrice());
                dto.setQuantity(list.getQuantity());
                dto.setAddress(list.getLogin().getAddress());
                dto.setTime(list.getOrderPlacedTime());
                response.add(dto);
            }
        }
        return response;
    }
}
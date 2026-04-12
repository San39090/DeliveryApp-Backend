package com.deliverybackend.delivery.admin.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.CancelledResponseDto;
import com.deliverybackend.delivery.admin.dto.OrderStatusReponseDto;
import com.deliverybackend.delivery.admin.dto.OrderUpdateRequestDto;
import com.deliverybackend.delivery.admin.dto.SingleOrderUpdateRequestDto;
import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.user.dto.OrderStatusWholeRequestDto;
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
        orderStatus.setModifiedAt(LocalDateTime.now());
        orderRepository.save(orderStatus);
    }

    public List<OrderStatusReponseDto> pendingItems() {
        List<Order> lists = orderRepository.pendingOrders();
        List<OrderStatusReponseDto> response = new ArrayList<>();
        for (Order list : lists) {
            OrderStatusReponseDto dto = new OrderStatusReponseDto();
            dto.setEmail(list.getLogin().getEmail());
            dto.setId(list.getId());
            dto.setCategory(list.getCategory());
            dto.setProductName(list.getName());
            dto.setName(list.getLogin().getName());
            dto.setOrderStatus(list.getOrderStatus());
            dto.setPhoneNumber(list.getLogin().getPhoneNumber());
            dto.setPrice(list.getPrice());
            dto.setQuantity(list.getQuantity());
            dto.setAddress(list.getLogin().getAddress());
            dto.setTime(list.getOrderPlacedTime());
            dto.setOrderId(list.getOrderId());
            dto.setImageUrl(list.getImageUrl());
            dto.setAddress(list.getLogin().getAddress());
            response.add(dto);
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
                dto.setCategory(list.getCategory());
                dto.setImageUrl(list.getImageUrl());
                response.add(dto);
            }
        }
        return response;
    }

    public List<CancelledResponseDto> cancelledOrders(){
        List<Order> cancelledOrders = orderRepository.cancelledOrders();
        List<CancelledResponseDto> responses = new ArrayList<>();
        for(Order item:cancelledOrders){
            CancelledResponseDto response = new CancelledResponseDto();
            response.setOrderId(item.getOrderId());
            response.setCancelledOn(item.getModifiedAt());
            response.setCategoryName(item.getCategory());
            response.setCustomerName(item.getLogin().getName());
            response.setPhoneNumber(item.getLogin().getPhoneNumber());
            response.setPrice(item.getPrice());
            response.setProductName(item.getName());
            response.setQuantity(item.getQuantity());
            response.setImageUrl(item.getImageUrl());
            response.setReason(item.getReason());
            responses.add(response);
        }
        return responses;
    }

    public void updateOrderStatusWhole(OrderStatusWholeRequestDto request){
        List<Order> orders = orderRepository.updateOrderStatus(request.getOrderId());
        List<Order> updateOrderStatus = new ArrayList<>();
        for(Order order : orders){
            order.setOrderStatus(request.getOrderStatus());
            order.setModifiedAt(LocalDateTime.now());
            order.setReason(request.getReason());
            updateOrderStatus.add(order);
        }
        orderRepository.saveAll(updateOrderStatus);
    }

    public void updateSingleOrder(SingleOrderUpdateRequestDto request){
        Order order = orderRepository.findById(request.getId()).orElseThrow(() -> new CustomException("Not found", "Order not present"));
        order.setModifiedAt(LocalDateTime.now());
        order.setOrderStatus(request.getOrderStatus());
        order.setReason(request.getReason());
        orderRepository.save(order);
    }
}
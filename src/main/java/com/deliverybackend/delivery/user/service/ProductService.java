package com.deliverybackend.delivery.user.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.entities.Items;
import com.deliverybackend.delivery.admin.repositories.ItemsRepository;
import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.user.dto.DashboardResponseDto;
import com.deliverybackend.delivery.user.dto.OrderRequestDto;
import com.deliverybackend.delivery.user.dto.OrderResponseDto;
import com.deliverybackend.delivery.user.dto.SimilarProductsResponseDto;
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
    UserRepository loginRepository;

    public List<DashboardResponseDto> getDashboard() {
        List<DashboardResponseDto> response = new ArrayList<>();
        List<Items> dtos = itemsRepository.getItems();
        for (Items dto : dtos) {
            DashboardResponseDto item = new DashboardResponseDto();
            item.setCategory(dto.getCategory().getName());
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

    public void saveItem(List<OrderRequestDto> requests) {
        for (OrderRequestDto request : requests) {
            Order order = new Order();
            order.setOrderPlacedTime(LocalDateTime.now());
            order.setPrice(request.getPrice());
            order.setQuantity(request.getQuantity());
            order.setName(request.getName());
            order.setOrderStatus("Order Placed");
            User user = loginRepository.findById(request.getUserId())
                    .orElseThrow(() -> new CustomException("Not found", "User not found"));
            order.setLogin(user);
            orderRepository.save(order);
        }
    }

    public List<OrderResponseDto> getOrders(Long id) {
        List<OrderResponseDto> response = new ArrayList<>();
        User user = loginRepository.findById(id).orElseThrow(() -> new CustomException("Not found", "User not found"));
        List<Order> orders = orderRepository.findByAllId(id);
        for (Order order : orders) {
            OrderResponseDto dto = new OrderResponseDto();
            dto.setName(user.getName());
            dto.setProductName(order.getName());
            dto.setOrderStatus(order.getOrderStatus());
            dto.setPrice(order.getPrice());
            dto.setQuantity(order.getQuantity());
            response.add(dto);
        }
        return response;
    }

    public List<SimilarProductsResponseDto> getSimilar(Long categoryId) {
        List<Items> items = itemsRepository.fetchSimilarItems(categoryId);
        List<SimilarProductsResponseDto> responses = new ArrayList<>();
        for (Items item : items) {
            SimilarProductsResponseDto response = new SimilarProductsResponseDto();
            response.setId(item.getId());
            response.setName(item.getName());
            response.setImage(item.getPhoto());
            response.setCost(item.getPrice());
            response.setDiscount(item.getDiscount());
            responses.add(response);
        }
        return responses;
    }

    public Items getItemDetails(Long id) {
        Optional<Items> response = itemsRepository.findById(id);
        if (response.isPresent()) {
            return response.get();
        }
        throw new CustomException("Not found", "product not found");
    }
}

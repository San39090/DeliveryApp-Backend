package com.deliverybackend.delivery.user.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.deliverybackend.delivery.admin.entities.Items;
import com.deliverybackend.delivery.user.dto.DashboardResponseDto;
import com.deliverybackend.delivery.user.dto.OrderRequestDto;
import com.deliverybackend.delivery.user.dto.OrderResponseDto;
import com.deliverybackend.delivery.user.dto.SimilarProductsResponseDto;
import com.deliverybackend.delivery.user.service.ProductService;

@RestController
@CrossOrigin
public class ProductController {

    @Autowired
    ProductService dashboardService;

    @Autowired 
    ProductService productService;
    
    @GetMapping("/api/v1/getDashboard")
    public ResponseEntity<List<DashboardResponseDto>> getItems(){
        List<DashboardResponseDto> response = dashboardService.getDashboard();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/api/v1/order/success")
    public ResponseEntity<String> saveOrders(@RequestBody List<OrderRequestDto> request){
        if(request==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Cart is empty");
        }
        productService.saveItem(request);
        return ResponseEntity.status(HttpStatus.OK).body("Order Placed Successfully");
    }

    @GetMapping("/api/v1/orders/{id}")
    public ResponseEntity<List<OrderResponseDto>> getMyOrders(@PathVariable Long id){
        List<OrderResponseDto> response = productService.getOrders(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/api/v1/similar-items")
    public ResponseEntity<List<SimilarProductsResponseDto>> similarItems(@RequestParam Long categoryId){
        List<SimilarProductsResponseDto> response = productService.getSimilar(categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/api/v1/product/details")
    public ResponseEntity<Items> productDetails(@RequestParam Long id){
        Items response = productService.getItemDetails(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}

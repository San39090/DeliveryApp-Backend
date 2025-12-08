package com.deliverybackend.delivery.admin.controllers;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.deliverybackend.delivery.admin.dto.ItemsRequestDto;
import com.deliverybackend.delivery.admin.service.ItemsService;

@RestController
@CrossOrigin
public class ItemsController {

    @Autowired
    ItemsService itemsService;

    
    @PostMapping("/api/v1/additems")
    public ResponseEntity<String> saveItems(@RequestBody ItemsRequestDto request){
        if(request==null ){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Empty fields");
        }
        itemsService.storeItems(request);
        return ResponseEntity.status(HttpStatus.OK).body("Product saved successfully");
    }

    @PutMapping("/api/v1/edititems/{id}")
    public ResponseEntity<String> editItems(@RequestBody ItemsRequestDto request,@PathVariable Long id){
        if(request == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Empty Request");
        }
        itemsService.modifyItems(request,id);
        return ResponseEntity.status(HttpStatus.OK).body("Product updated successfully");
    }

    @GetMapping("/api/v1/delete/{id}")
    public ResponseEntity<String> deleteItems(@PathVariable Long id){
        itemsService.removeItem(id);
        return ResponseEntity.status(HttpStatus.OK).body("Item removed successfully");
    }
}

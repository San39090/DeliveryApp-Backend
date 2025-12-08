package com.deliverybackend.delivery.admin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.ItemsRequestDto;
import com.deliverybackend.delivery.admin.entities.Items;
import com.deliverybackend.delivery.admin.repositories.ItemsRepository;
import com.deliverybackend.delivery.common.CustomException;

@Service
public class ItemsService {

    @Autowired
    ItemsRepository itemsRepository;
    
    public void storeItems(ItemsRequestDto request){
        Items items = new Items();
        items.setCategory(request.getCategory());
        items.setDescription(request.getDescription());
        items.setName(request.getName());
        items.setPrice(request.getPrice());
        items.setStatus(true);
        items.setQuantity(request.getQuantity());
        items.setPhoto(request.getPhoto());
        itemsRepository.save(items);
    }

    public void removeItem(Long id){
        Items item = itemsRepository.findById(id).orElseThrow(()->new CustomException("Not found", "Error removing item"));
        item.setStatus(false);
        itemsRepository.save(item);
    }

    public void modifyItems(ItemsRequestDto request,Long id){
        Items items = itemsRepository.findById(id).orElseThrow(()->new CustomException("Not Found", "Product not found"));
        items.setCategory(request.getCategory());
        items.setName(request.getName());
        items.setDescription(request.getDescription());
        items.setPhoto(request.getPhoto());
        items.setPrice(request.getPrice());
        items.setQuantity(request.getQuantity());
        items.setStatus(true);
        itemsRepository.save(items);
    }
}

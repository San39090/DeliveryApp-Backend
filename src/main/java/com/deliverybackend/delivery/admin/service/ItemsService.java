package com.deliverybackend.delivery.admin.service;

import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.ItemsRequestDto;
import com.deliverybackend.delivery.admin.entities.Items;
import com.deliverybackend.delivery.admin.repositories.ItemsRepository;
import com.deliverybackend.delivery.common.CustomException;

@Service
public class ItemsService {

    ItemsRepository itemsRepository;
    
    public void storeItems(ItemsRequestDto request){
        Items items = new Items();
        items.setCategory(request.getCategory());
        items.setDescription(request.getDescription());
        items.setName(request.getName());
        items.setPrice(request.getPrice());
        items.setStatus(true);
        itemsRepository.save(items);
    }

    public void removeItem(Long id){
        Items item = itemsRepository.findById(id).orElseThrow(()->new CustomException("Not found", "Error removing item"));
        item.setStatus(false);
        itemsRepository.save(item);
    }
}

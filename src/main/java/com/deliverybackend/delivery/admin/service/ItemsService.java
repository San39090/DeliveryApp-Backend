package com.deliverybackend.delivery.admin.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.ItemsRequestDto;
import com.deliverybackend.delivery.admin.entities.Category;
import com.deliverybackend.delivery.admin.entities.Items;
import com.deliverybackend.delivery.admin.repositories.CategoryRepository;
import com.deliverybackend.delivery.admin.repositories.ItemsRepository;
import com.deliverybackend.delivery.common.CustomException;

@Service
public class ItemsService {

    @Autowired
    ItemsRepository itemsRepository;

    @Autowired
    CategoryRepository categoryRepository;
    
    public void storeItems(ItemsRequestDto request){
        Items items = new Items();
        Optional<Category> optionalCategory = categoryRepository.findByNameAndStatus(request.getCategory());
        if(optionalCategory.isPresent()){
            items.setCategory(optionalCategory.get());
        }
        items.setDescription(request.getDescription());
        items.setName(request.getName());
        items.setPrice(request.getPrice());
        items.setStatus(true);
        items.setQuantity(request.getQuantity());
        items.setPhoto(request.getPhoto());
        items.setDiscount(request.getDiscount());
        items.setPercent(request.getPercent());
        itemsRepository.save(items);
    }

    public void removeItem(Long id){
        Items item = itemsRepository.findById(id).orElseThrow(()->new CustomException("Not found", "Error removing item"));
        item.setStatus(false);
        itemsRepository.save(item);
    }

    public void modifyItems(ItemsRequestDto request,Long id){
        Items items = itemsRepository.findById(id).orElseThrow(()->new CustomException("Not Found", "Product not found"));
        Optional<Category> optionalCategory = categoryRepository.findByNameAndStatus(request.getCategory());
        if(optionalCategory.isPresent()){
            items.setCategory(optionalCategory.get());
        }
        items.setName(request.getName());
        items.setDescription(request.getDescription());
        items.setPhoto(request.getPhoto());
        items.setPrice(request.getPrice());
        items.setQuantity(request.getQuantity());
        items.setDiscount(request.getDiscount());
        items.setPercent(request.getPercent());
        items.setStatus(true);
        itemsRepository.save(items);
    }
}

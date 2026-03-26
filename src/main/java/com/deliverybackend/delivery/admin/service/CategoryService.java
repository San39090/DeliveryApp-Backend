package com.deliverybackend.delivery.admin.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.CategoryRequestDto;
import com.deliverybackend.delivery.admin.dto.CategoryResponseDto;
import com.deliverybackend.delivery.admin.entities.Category;
import com.deliverybackend.delivery.admin.repositories.CategoryRepository;
import com.deliverybackend.delivery.common.CustomException;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;
    
    public void addCategory(CategoryRequestDto request){
        Optional<Category> present = categoryRepository.findByNameAndStatus(request.getName());
        if(present.isPresent()){
            throw new RuntimeException("Category already exists "+request.getName());   
        }
        Category category = new Category();
        category.setFullUnits(request.getFullUnits());
        category.setName(request.getName());
        category.setPhoto(request.getPhoto());
        category.setShortUnits(request.getShortUnits());
        category.setStatus(true);
        categoryRepository.save(category);
    }

    public List<CategoryResponseDto> getCategory(){
        List<CategoryResponseDto> response = new ArrayList<>();
        List<Category> category = categoryRepository.getCategories();
        if(category.isEmpty()){
            throw new RuntimeException("No Categories are present");
        }
        for(Category dtos:category){
            CategoryResponseDto dto = new CategoryResponseDto();
            dto.setFullUnits(dtos.getFullUnits());
            dto.setId(dtos.getId());
            dto.setName(dtos.getName());
            dto.setPhoto(dtos.getPhoto());
            dto.setShortUnits(dtos.getShortUnits());
            response.add(dto);
        }
        return response;
    }

    public void updateCategory(Long id,CategoryRequestDto request){
        Category category = categoryRepository.findById(id).orElseThrow(()->new CustomException("Not found", "category not found"));
        category.setFullUnits(request.getFullUnits());
        category.setName(request.getName());
        category.setPhoto(request.getPhoto());
        category.setShortUnits(request.getShortUnits());
        categoryRepository.save(category);
    }

    public void removeCategory(Long id){
        Category category = categoryRepository.findById(id).orElseThrow(()->new CustomException("Not found","category not found"));
        category.setStatus(false);
        categoryRepository.save(category);
    }
}

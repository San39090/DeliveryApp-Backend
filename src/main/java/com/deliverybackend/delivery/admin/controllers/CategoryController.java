package com.deliverybackend.delivery.admin.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.deliverybackend.delivery.admin.dto.CategoryRequestDto;
import com.deliverybackend.delivery.admin.dto.CategoryResponseDto;
import com.deliverybackend.delivery.admin.service.CategoryService;

@RestController
public class CategoryController {

    @Autowired
    CategoryService categoryService;
    
    @PostMapping("/api/v1/savecategory")
    public ResponseEntity<String> registerCategory(@RequestBody CategoryRequestDto request ){
        if(request == null){
            return ResponseEntity.status(HttpStatus.OK).body("List is empty");
        }
        categoryService.addCategory(request);
        return ResponseEntity.status(HttpStatus.OK).body("Category added successfully");
    }

    @GetMapping("/api/v1/getcategories")
    public ResponseEntity<List<CategoryResponseDto>> listCategory(){
        List<CategoryResponseDto> response = categoryService.getCategory();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/api/v1/editcategory/{id}")
    public ResponseEntity<String> editCategory(@PathVariable Long id, @RequestBody CategoryRequestDto request){
        categoryService.updateCategory(id,request);
        return ResponseEntity.status(HttpStatus.OK).body("category updated successfully");
    }

    @PatchMapping("/api/v1/deletecategory/{id}")
    public ResponseEntity<String> deletecategory(@PathVariable Long id){
        categoryService.removeCategory(id);
        return ResponseEntity.status(HttpStatus.OK).body("Category removed successfully");
    }
}

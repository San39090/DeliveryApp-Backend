package com.deliverybackend.delivery.admin.controllers;

import java.util.List;
import java.util.Optional;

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

import com.deliverybackend.delivery.admin.dto.AdminEditRequestDto;
import com.deliverybackend.delivery.admin.dto.AdminLoginRequestDto;
import com.deliverybackend.delivery.admin.dto.AdminLoginResponseDto;
import com.deliverybackend.delivery.admin.dto.AdminRequestDto;
import com.deliverybackend.delivery.admin.dto.AdminResponseDto;
import com.deliverybackend.delivery.admin.dto.TokenValidationRequestDto;
import com.deliverybackend.delivery.admin.entities.Admin;
import com.deliverybackend.delivery.admin.service.AdminService;
import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.common.JwUtil;

@RestController
public class AdminController {

    @Autowired
    AdminService adminService;

    @Autowired
    JwUtil jwutil;
    
    @PostMapping("/api/v1/createadmin")
    public ResponseEntity<String> registerAdmin(@RequestBody AdminRequestDto request){
        if(request==null){
            return ResponseEntity.status(HttpStatus.OK).body("Empty fields");
        }
        String res = adminService.saveAdmin(request);
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @GetMapping("/api/v1/getadmins")
    public ResponseEntity<List<AdminResponseDto>> listAdmins(){
        List<AdminResponseDto> response = adminService.getAdmins();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/api/v1/editadmin/{id}")
    public ResponseEntity<String> updateAdmin(@PathVariable Long id,@RequestBody AdminEditRequestDto request){
        if(request ==null){
            return ResponseEntity.status(HttpStatus.OK).body("Empty fields");
        }
        adminService.editAdmin(id,request);
        return ResponseEntity.status(HttpStatus.OK).body("admin edited successfully");
    }

    @PatchMapping("/api/v1/deleteadmin/{id}")
    public ResponseEntity<String> deleteAdmin(@PathVariable Long id){
        adminService.removeAdmin(id);
        return ResponseEntity.status(HttpStatus.OK).body("admin deleted successfully");
    }

    @GetMapping("/api/v1/getadmin/{id}")
    public ResponseEntity<AdminResponseDto> adminById(@PathVariable Long id){
        AdminResponseDto response = adminService.adminId(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/api/v1/admin/login")
    public ResponseEntity<AdminLoginResponseDto> loginAdmin(@RequestBody AdminLoginRequestDto request){
        if(request==null){
            throw new CustomException("Empty Request", "Payload is empty");
        }
        AdminLoginResponseDto foundAdmin = adminService.adminLogin(request);
        return ResponseEntity.status(HttpStatus.OK).body(foundAdmin);
    }

    @PostMapping("/api/v1/validatetoken")
    public ResponseEntity<Boolean> validateToken(@RequestBody TokenValidationRequestDto request){
        if(request == null){
            throw new CustomException("Empty Request", "Payload is not present");
        }
        Boolean status = jwutil.validateToken(request.getToken(), request.getEmail());
        return ResponseEntity.status(HttpStatus.OK).body(status);
    }
}

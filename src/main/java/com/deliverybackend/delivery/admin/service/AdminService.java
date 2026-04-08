package com.deliverybackend.delivery.admin.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.AdminEditRequestDto;
import com.deliverybackend.delivery.admin.dto.AdminLoginRequestDto;
import com.deliverybackend.delivery.admin.dto.AdminLoginResponseDto;
import com.deliverybackend.delivery.admin.dto.AdminRequestDto;
import com.deliverybackend.delivery.admin.dto.AdminResponseDto;
import com.deliverybackend.delivery.admin.entities.Admin;
import com.deliverybackend.delivery.admin.repositories.AdminRepository;
import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.common.JwUtil;

@Service
public class AdminService {

    @Autowired
    AdminRepository adminRepository;

    @Autowired
    JwUtil jwt;
    
    public String saveAdmin(AdminRequestDto request){
        Optional<Admin> present = adminRepository.findByEmail(request.getEmail().toLowerCase(),true);
        if(present.isPresent()){
            throw new CustomException("Found email", "User already exists");
        }
        Admin admin = new Admin();
        admin.setEmail(request.getEmail().toLowerCase());
        admin.setName(request.getName());
        admin.setPassword(request.getPassword());
        admin.setPhoneNumber(request.getPhoneNumber());
        admin.setRole(request.getRole());
        admin.setStatus(true);
        adminRepository.save(admin);
        return "User created";
    }

    public List<AdminResponseDto> getAdmins(){
        List<AdminResponseDto> response = new ArrayList<>();
        List<Admin> datas = adminRepository.fetchPresent();
        for(Admin data:datas){
            AdminResponseDto dto = new AdminResponseDto();
            dto.setEmail(data.getEmail());
            dto.setId(data.getId());
            dto.setName(data.getName());
            dto.setPhoneNumber(data.getPhoneNumber());
            dto.setRole(data.getRole());
            response.add(dto);
        }
        return response;
    }

    public void editAdmin(Long id,AdminEditRequestDto request){
        Admin admin = adminRepository.findById(id).orElseThrow(()-> new CustomException("Not Found","Admin does not exist"));
        admin.setEmail(request.getEmail().toLowerCase());
        admin.setName(request.getName());
        admin.setPhoneNumber(request.getPhoneNumber());
        admin.setRole(request.getRole());
        adminRepository.save(admin);
    }

    public void removeAdmin(Long id){
        Admin admin = adminRepository.findById(id).orElseThrow(()-> new CustomException("Not found", "Admin not found"));
        admin.setStatus(false);
        adminRepository.save(admin);
    }

    public AdminResponseDto adminId(Long id){
        Admin admin = adminRepository.findById(id).orElseThrow(()-> new CustomException("Not found", "Admin not found"));
        AdminResponseDto dto = new AdminResponseDto();
        dto.setEmail(admin.getEmail().toLowerCase());
        dto.setId(admin.getId());
        dto.setName(admin.getName());
        dto.setPhoneNumber(admin.getPhoneNumber());
        dto.setRole(admin.getRole());
        return dto;
    }

    public AdminLoginResponseDto adminLogin(AdminLoginRequestDto request){
        Optional<Admin> adminOptional = adminRepository.findByEmail(request.getEmail().toLowerCase(), true);
        if(!adminOptional.isPresent()){
            throw new CustomException("Not found", "Admin not found");
        }
        Admin admin = adminOptional.get();
        if(!admin.getPassword().equals(request.getPassword())){
            throw new CustomException("Admin found", "Incorrect Password");
        }
        String token = jwt.generateToken(admin.getEmail());
        AdminLoginResponseDto response = new AdminLoginResponseDto();
        response.setId(admin.getId());
        response.setPhoneNumber(admin.getPhoneNumber());
        response.setUserName(admin.getName());
        response.setToken(token);
        response.setRole(admin.getRole());
        return response;
    }
}

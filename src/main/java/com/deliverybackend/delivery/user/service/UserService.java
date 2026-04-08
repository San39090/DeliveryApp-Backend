package com.deliverybackend.delivery.user.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.CustomerResponseDto;
import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.common.JwUtil;
import com.deliverybackend.delivery.user.dto.LocationRequestDto;
import com.deliverybackend.delivery.user.dto.LoginRequestDto;
import com.deliverybackend.delivery.user.dto.LoginResponseDto;
import com.deliverybackend.delivery.user.dto.ProfileResponseDto;
import com.deliverybackend.delivery.user.dto.RegisterRequestDto;
import com.deliverybackend.delivery.user.entities.User;
import com.deliverybackend.delivery.user.repositories.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository loginRepository;

    @Autowired
    JwUtil jwUtil;

    public LoginResponseDto loginUser(LoginRequestDto request) {
        String email = request.getUserName().toLowerCase();
        String password = request.getPassword();
        User user = loginRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException("Not found", "User not found"));
        LoginResponseDto dto = new LoginResponseDto();
        if(!user.getPassword().equals(password)){
            throw new CustomException("Invalid Credentials", "Incorrect Password");
        }
        String token = jwUtil.generateToken(user.getEmail());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setId(user.getId());
        dto.setToken(token);
        return dto;
    }

    public void registerUser(RegisterRequestDto request){
        Optional<User> existingUser = loginRepository.findByEmail(request.getEmail().toLowerCase());
        if(existingUser.isPresent()){
            throw new CustomException("User found", "User already exists");
        }
        User login = new User();
        login.setEmail(request.getEmail().toLowerCase());
        login.setName(request.getName());
        login.setPassword(request.getPassword());
        login.setPhoneNumber(request.getPhoneNumber());
        login.setAddress(request.getAddress());
        login.setCreatedAt(LocalDateTime.now());
        login.setModifiedAt(LocalDateTime.now());
        loginRepository.save(login);
    }

    public ProfileResponseDto getProfile(Long id){
        User login = loginRepository.findById(id).orElseThrow(()->new CustomException("Not Found", "No profile information"));
        ProfileResponseDto response = new ProfileResponseDto();
        response.setEmail(login.getEmail());
        response.setName(login.getName());
        response.setAddress(login.getAddress());
        response.setCreatedAt(login.getCreatedAt());
        response.setPhoneNumber(login.getPhoneNumber());
        return response;
    }

    public List<CustomerResponseDto> getAllCustomers(){
        List<CustomerResponseDto> customerDtos = new ArrayList<>();
        List<User> customers = loginRepository.findAll();
        for(User customer:customers){
            CustomerResponseDto dto = new CustomerResponseDto();
            dto.setName(customer.getName());
            dto.setEmail(customer.getEmail());
            dto.setId(customer.getId());
            dto.setPhoneNumber(customer.getPhoneNumber());
            dto.setLocationUrl(customer.getLocationUrl());
            dto.setAddress(customer.getAddress());
            customerDtos.add(dto);
        }
        return customerDtos;
    }

    public void saveLocation(LocationRequestDto request){
        User user = loginRepository.findById(request.getUserId()).orElseThrow(()->new CustomException("Not found", "User not found"));
        user.setLocationUrl(request.getLocationUrl());
        loginRepository.save(user);
    }

    public String editProfile(RegisterRequestDto request, Long id){
        User user = loginRepository.findById(id).orElseThrow(()->new CustomException("Not found", "User not found"));
        user.setEmail(request.getEmail().toLowerCase());
        user.setAddress(request.getAddress());
        user.setName(request.getName());
        user.setPassword(request.getPassword());
        user.setAddress(request.getAddress());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setModifiedAt(LocalDateTime.now());
        loginRepository.save(user);
        return "Success";
    }

    public Boolean verifyEmail(String email){
        Optional<User> user = loginRepository.findByEmail(email);
        return user.isPresent();
    }
}

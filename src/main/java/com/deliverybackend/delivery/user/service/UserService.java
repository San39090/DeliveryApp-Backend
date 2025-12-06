package com.deliverybackend.delivery.user.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.common.CustomException;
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

    public LoginResponseDto loginUser(LoginRequestDto request) {
        String email = request.getUserName();
        String password = request.getPassword();
        User user = loginRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException("Not found", "User not found"));
        LoginResponseDto dto = new LoginResponseDto();
        if(!user.getPassword().equals(password)){
            throw new CustomException("Invalid Credentials", "Incorrect Password");
        }
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setId(user.getId());
        return dto;
    }

    public void registerUser(RegisterRequestDto request){
        User login = new User();
        login.setEmail(request.getEmail());
        login.setName(request.getName());
        login.setPassword(request.getPassword());
        login.setPhoneNumber(request.getPhoneNumber());
        loginRepository.save(login);
    }

    public ProfileResponseDto getProfile(Long id){
        User login = loginRepository.findById(id).orElseThrow(()->new CustomException("Not Found", "No profile information"));
        ProfileResponseDto response = new ProfileResponseDto();
        response.setEmail(login.getEmail());
        response.setName(login.getName());
        response.setPhoneNumber(login.getPhoneNumber());
        return response;
    }
}

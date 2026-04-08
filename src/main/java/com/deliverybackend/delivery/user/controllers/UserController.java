package com.deliverybackend.delivery.user.controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.deliverybackend.delivery.user.dto.LoginResponseDto;
import com.deliverybackend.delivery.user.dto.ProfileResponseDto;
import com.deliverybackend.delivery.user.dto.RegisterRequestDto;
import com.deliverybackend.delivery.user.entities.User;
import com.deliverybackend.delivery.common.CustomException;
import com.deliverybackend.delivery.user.dto.LocationRequestDto;
import com.deliverybackend.delivery.user.dto.LoginRequestDto;
import com.deliverybackend.delivery.user.service.UserService;

@RestController
@CrossOrigin
public class UserController {

    @Autowired
    UserService loginService;
    
    @PostMapping("/api/v1/authenticate")
    public ResponseEntity<LoginResponseDto> authenticateUser(@RequestBody LoginRequestDto request ){
        if(request==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        LoginResponseDto response = loginService.loginUser(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/api/v1/registerUser")
    public ResponseEntity<String> newUser(@RequestBody RegisterRequestDto request){
        if(request==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Fill all details");
        }
        loginService.registerUser(request);
        return ResponseEntity.status(HttpStatus.OK).body("User registered successfully");
    }

    @GetMapping("/api/v1/profile/{id}")
    public ResponseEntity<ProfileResponseDto> getProfileInfo(@PathVariable Long id){
        ProfileResponseDto response = loginService.getProfile(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/api/v1/profile/edit/{id}")
    public ResponseEntity<String> updateProfile(@PathVariable Long id, @RequestBody RegisterRequestDto request){
        if(request == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Empty request");
        }
        String res = loginService.editProfile(request,id);
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @PatchMapping("/api/v1/savelocation")
    public ResponseEntity<String> savelocation(@RequestBody LocationRequestDto request){
        if(request==null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Empty Request");
        }
        loginService.saveLocation(request);
        return ResponseEntity.status(HttpStatus.OK).body("Location saved successfully");
    }

    @PostMapping("/api/v1/verify/email")
    public ResponseEntity<Boolean> verifyEmail(@RequestBody String email){
        if(email == null){
            throw new CustomException("Empty request", "Email is empty");
        }
        Boolean status = loginService.verifyEmail(email);
        return ResponseEntity.status(HttpStatus.OK).body(status);
    }

}

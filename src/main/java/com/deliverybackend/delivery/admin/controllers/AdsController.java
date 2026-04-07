package com.deliverybackend.delivery.admin.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.deliverybackend.delivery.admin.dto.AdsSaveRequestDto;
import com.deliverybackend.delivery.admin.entities.Ads;
import com.deliverybackend.delivery.admin.service.AdsService;

@RestController
public class AdsController {
    @Autowired
    AdsService adsService;

    @PostMapping("/api/v1/admin/save-ads")
    public ResponseEntity<String> saveAds(@RequestBody AdsSaveRequestDto adsSaveRequestDto){
        if(adsSaveRequestDto == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Empty Request");
        }
        String response = adsService.saveAds(adsSaveRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("/api/v1/admin/remove-ads/{id}")
    public ResponseEntity<String> removeAds(@PathVariable Long id){
        String response = adsService.removeAds(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/api/v1/admin/active-ads")
    public ResponseEntity<List<Ads>> activeAds(){
        List<Ads> ads = adsService.activeAds();
        return ResponseEntity.status(HttpStatus.OK).body(ads);
    }

}

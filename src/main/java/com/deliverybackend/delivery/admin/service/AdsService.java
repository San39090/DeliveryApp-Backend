package com.deliverybackend.delivery.admin.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deliverybackend.delivery.admin.dto.AdsSaveRequestDto;
import com.deliverybackend.delivery.admin.entities.Ads;
import com.deliverybackend.delivery.admin.repositories.AdsRepository;
import com.deliverybackend.delivery.common.CustomException;

@Service
public class AdsService {

    @Autowired
    AdsRepository adsRepository;
    
    public String saveAds(AdsSaveRequestDto request){
        Ads ads = new Ads();
        ads.setImageUrl(request.getImageUrl());
        ads.setActive(true);
        ads.setCreatedAt(LocalDateTime.now());
        adsRepository.save(ads);
        return "Ad saved successfully";
    }

    public String removeAds(Long id){
        Ads ads = adsRepository.findById(id).orElseThrow(()-> new CustomException("Not Found", "Ad not found"));
        ads.setActive(false);
        adsRepository.save(ads);
        return "Ad removed successfully";
    }

    public List<Ads> activeAds(){
        List<Ads> ads = adsRepository.getActive();
        if(ads.isEmpty()){
            return new ArrayList<>();
        }
        return ads;
    }
}

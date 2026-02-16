package com.deliverybackend.delivery.common;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KeepServerOn {
    
    @GetMapping("/health")
    public String server(){
        LocalDateTime time = LocalDateTime.now();
        return "Last Checked at "+time.toString();
    }
}

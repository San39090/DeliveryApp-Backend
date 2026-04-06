package com.deliverybackend.delivery.admin.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.deliverybackend.delivery.admin.entities.Ads;

@Repository
public interface AdsRepository extends JpaRepository<Ads,Long> {
    
    @Query(value = "SELECT * FROM Ads a WHERE a.active = true",nativeQuery = true)
    List<Ads> getActive();
}

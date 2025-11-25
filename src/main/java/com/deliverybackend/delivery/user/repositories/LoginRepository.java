package com.deliverybackend.delivery.user.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.deliverybackend.delivery.user.entities.Login;

public interface LoginRepository extends JpaRepository<Login,Long> {
    
    @Query(value = "select * from users where email = ?1",nativeQuery = true)
    Optional<Login> findByEmail(String email);
}

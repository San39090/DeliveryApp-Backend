package com.deliverybackend.delivery.user.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.deliverybackend.delivery.user.entities.User;

public interface UserRepository extends JpaRepository<User,Long> {
    
    @Query(value = "select * from users where email = ?1",nativeQuery = true)
    Optional<User> findByEmail(String email);
}

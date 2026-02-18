package com.deliverybackend.delivery.admin.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.deliverybackend.delivery.admin.entities.Admin;

@Repository
public interface AdminRepository extends JpaRepository<Admin,Long> {
    
    @Query(value = "select * from admins where email = ?1 and status = TRUE",nativeQuery = true)
    Optional<Admin> findByEmail(String email,Boolean status);

    @Query (value  = "select * from admins where status = TRUE",nativeQuery = true)
    List<Admin> fetchPresent();
}

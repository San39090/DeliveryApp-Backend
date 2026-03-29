package com.deliverybackend.delivery.admin.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.deliverybackend.delivery.admin.entities.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
    
    @Query(value = "select * from category_table where name = ?1 and status = TRUE",nativeQuery = true)
    Optional<Category>findByNameAndStatus(String name);

    @Query(value = "select * from category_table where status = TRUE",nativeQuery = true)
    List<Category> getCategories();
}

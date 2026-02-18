package com.deliverybackend.delivery.admin.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.deliverybackend.delivery.admin.entities.Items;

@Repository
public interface ItemsRepository extends JpaRepository<Items,Long> {

    @Query(value = "select * from items_table where status = TRUE",nativeQuery = true)
    List<Items> getItems();

    @Query(value = "select * from items_table where item_category_id = ?1",nativeQuery = true)
    List<Items>fetchSimilarItems(Long categoryId);
}

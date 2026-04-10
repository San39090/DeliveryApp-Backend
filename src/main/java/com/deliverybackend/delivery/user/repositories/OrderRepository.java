package com.deliverybackend.delivery.user.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.deliverybackend.delivery.user.entities.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    @Query(value = "Select * from orders_details where user_order_id = ?1 and order_status not in ('Delivered','Order Cancelled')",nativeQuery = true)
    List<Order> findByAllId(Long id);

    @Query(value = "select * from orders_details where id=?1",nativeQuery = true)
    Optional<Order> findBySingleId(Long id);

    @Query(value = "select * from orders_details where order_status = 'Delivered' order by order_placed_time desc", nativeQuery = true)
    Optional<List<Order>> completedDeliveries();

    @Query(value = "select * from orders_details where order_status not in ('Delivered','Order Cancelled') order by order_placed_time asc", nativeQuery = true)
    List<Order> pendingOrders();

    @Query(value = "Select o.* from orders_details o join users u on o.user_order_id = u.id where u.id = ?1 order by o.order_placed_time desc",nativeQuery = true)
    List<Order> findByUserId(Long id);

    @Query(value = "Select * from orders_details where order_status = 'Order Cancelled'",nativeQuery = true)
    List<Order> cancelledOrders();

    @Query(value = "Select * orders_details where order_status != 'Order Cancelled' and orderId = ?2",nativeQuery = true)
    List<Order> updateOrderStatus(String orderStatus,String orderId);
}

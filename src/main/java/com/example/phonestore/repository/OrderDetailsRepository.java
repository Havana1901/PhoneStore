package com.example.phonestore.repository;

import com.example.phonestore.model.Order;
import com.example.phonestore.model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderDetailsRepository extends JpaRepository<OrderDetail, Long> {
    OrderDetail save(OrderDetail orderDetail);

    List<OrderDetail> findByOrder(Order order);
}

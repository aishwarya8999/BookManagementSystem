package com.example.Book.Management.System.repository;

import com.example.Book.Management.System.model.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository <OrderEntity, Long>
{
    OrderEntity findByRazorpayOrderId(String razorpayOrderId);

    List<OrderEntity> findByUser_Id(Long userId);

}

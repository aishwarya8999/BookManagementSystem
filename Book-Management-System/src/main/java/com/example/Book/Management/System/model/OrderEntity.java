package com.example.Book.Management.System.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "orders")
@Getter
@Setter
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="razorpay_order_id")
    private String razorpayOrderId;

    @Column(name="payment_mode")
    private String paymentMode;

    @Column(name="payment_status")
    private String paymentStatus;

    private Integer amount;

    @ManyToOne
    @JoinColumn(name="user_id", nullable=false)
    private User user;

    @ManyToOne
    @JoinColumn(name="book_id", nullable=false)
    private Book book;

    private int quantity;

    private double totalPrice;
}

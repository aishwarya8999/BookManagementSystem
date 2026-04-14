package com.example.Book.Management.System;

import com.example.Book.Management.System.model.Book;
import com.example.Book.Management.System.model.OrderEntity;
import com.example.Book.Management.System.model.User;
import com.example.Book.Management.System.repository.BookRepository;
import com.example.Book.Management.System.repository.OrderRepository;
import com.example.Book.Management.System.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private BookRepository bookRepository;

    @GetMapping
    public List<OrderEntity> getAllOrders() {
        return orderRepo.findAll();
    }

    @GetMapping("/users/{userId}")
    public List<OrderEntity> getOrdersByUser(@PathVariable Long userId) {
        return orderRepo.findByUser_Id(userId);
    }

    // ADD THIS METHOD TO SAVE AN ORDER
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest orderRequest) {

        System.out.println("CREATE ORDER API HIT");

        User user = userRepo.findById(orderRequest.getUserId())
                .orElse(null);

        if (user == null)
            return ResponseEntity.badRequest().body("Invalid user");

        Book book = bookRepository.findById(orderRequest.getBookId())
                .orElse(null);

        if (book == null)
            return ResponseEntity.badRequest().body("Invalid book");

        OrderEntity order = new OrderEntity();
        order.setUser(user);
        order.setBook(book);
        order.setQuantity(orderRequest.getQuantity());
        order.setTotalPrice(orderRequest.getTotalPrice());
        order.setPaymentStatus("PAID");
        order.setPaymentMode(orderRequest.getPaymentMode());
        order.setRazorpayOrderId(orderRequest.getRazorpayOrderId());

        OrderEntity savedOrder = orderRepo.save(order);

        System.out.println("ORDER SAVED WITH ID = " + savedOrder.getId());

        return ResponseEntity.ok(savedOrder);
    }


    public static class OrderRequest {
        private Long userId;
        private Long bookId;
        private int quantity;
        private double totalPrice;
        private String paymentMode;
        private String razorpayOrderId;

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public Long getBookId() {
            return bookId;
        }

        public void setBookId(Long bookId) {
            this.bookId = bookId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getTotalPrice() {
            return totalPrice;
        }

        public void setTotalPrice(double totalPrice) {
            this.totalPrice = totalPrice;
        }

        public String getPaymentMode() {
            return paymentMode;
        }

        public void setPaymentMode(String paymentMode) {
            this.paymentMode = paymentMode;
        }

        public String getRazorpayOrderId() {
            return razorpayOrderId;
        }

        public void setRazorpayOrderId(String razorpayOrderId) {
            this.razorpayOrderId = razorpayOrderId;
        }
    }
}




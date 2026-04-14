package com.example.Book.Management.System;

import org.springframework.http.MediaType;
import com.example.Book.Management.System.model.OrderEntity;
import com.example.Book.Management.System.model.User;
import com.example.Book.Management.System.repository.OrderRepository;
import com.example.Book.Management.System.repository.UserRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin("*")
public class PaymentController {

    private static final String KEY = "rzp_test_S9nlxORobdaGPk";
    private static final String SECRET = "0fR56W9SXYQTsdFQVlkdYLjo";

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private UserRepository userRepo;

    // =========================
    // CREATE ORDER
    // =========================
    @PostMapping(value = "/create-order", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createOrder(@RequestBody Map<String,Object> data) {

        try {

            Integer amount = Integer.parseInt(data.get("amount").toString()) * 100;
            Long userId = Long.parseLong(data.get("userId").toString());

            RazorpayClient client = new RazorpayClient(KEY, SECRET);

            JSONObject options = new JSONObject();
            options.put("amount", amount);
            options.put("currency", "INR");

            Order razorpayOrder = client.orders.create(options);

            // get user
            User user = userRepo.findById(userId).orElse(null);
            if(user == null){
                return ResponseEntity.badRequest().body("User not found");
            }

            // save in DB
            OrderEntity order = new OrderEntity();
            order.setAmount(amount);
            order.setPaymentMode("ONLINE");
            order.setPaymentStatus("CREATED");
            order.setRazorpayOrderId(razorpayOrder.get("id"));
            order.setUser(user);

            orderRepo.save(order);

            // send required data to frontend
            Map<String,Object> response = new HashMap<>();
            response.put("id", razorpayOrder.get("id"));
            response.put("amount", razorpayOrder.get("amount"));
            response.put("currency", "INR");

            System.out.println("RETURNING TO FRONTEND => " + response);
            return ResponseEntity.ok(response);

        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(500).body("Order creation failed");
        }
    }

    // =========================
    // VERIFY PAYMENT
    // =========================
    @PostMapping("/verify-payment")
    public ResponseEntity<?> verifyPayment(@RequestBody Map<String,String> data){

        String razorpayOrderId = data.get("razorpay_order_id");

        OrderEntity order = orderRepo.findByRazorpayOrderId(razorpayOrderId);

        if(order == null){
            return ResponseEntity.badRequest().body("Invalid Order");
        }

        order.setPaymentStatus("PAID");
        orderRepo.save(order);

        return ResponseEntity.ok("Payment Verified");
    }
}

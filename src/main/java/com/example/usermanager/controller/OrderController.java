package com.example.usermanager.controller;

import com.example.usermanager.dto.request.order.OrderRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @PostMapping
    public ResponseEntity<?> addOrder(@Valid @RequestBody OrderRequestDTO order) {
        return ResponseEntity.ok(order);
    }
}

package com.example.customerservice.controller;

import com.example.customerservice.dto.request.CustomerRequest;
import com.example.customerservice.dto.request.LoginRequest;
import com.example.customerservice.dto.response.CustomerResponse;
import com.example.customerservice.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customers")
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping("/register")
    public ResponseEntity<CustomerResponse> register(@RequestBody CustomerRequest customerRequest) {
        CustomerResponse response = customerService.register(customerRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> findById(@PathVariable Long id) {
        CustomerResponse response = customerService.findById(id);
        return ResponseEntity.ok(response);
    }


    @PutMapping("/login")
    public ResponseEntity<CustomerResponse> login(@RequestBody LoginRequest loginRequest) {
        CustomerResponse response = customerService.login(loginRequest);
        return ResponseEntity.ok(response);
    }
}

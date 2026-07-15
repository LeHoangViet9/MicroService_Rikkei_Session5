package com.example.customerservice.service;

import com.example.customerservice.dto.request.CustomerRequest;
import com.example.customerservice.dto.request.LoginRequest;
import com.example.customerservice.dto.response.CustomerResponse;
import com.example.customerservice.repository.CustomerRepository;

public interface CustomerService {
    CustomerResponse register(CustomerRequest customerRequest);
    CustomerResponse findById(Long id);
    CustomerResponse login(LoginRequest request);
}

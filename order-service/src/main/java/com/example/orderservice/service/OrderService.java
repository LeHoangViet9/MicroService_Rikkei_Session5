package com.example.orderservice.service;

import com.example.orderservice.dto.request.OrderRequest;
import com.example.orderservice.entity.Order;

public interface OrderService {
    Order createOrder(OrderRequest request);
    Order getOrderById(Long id);
}

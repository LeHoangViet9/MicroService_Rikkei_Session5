package com.example.orderservice.service.impl;

import com.example.orderservice.dto.request.OrderRequest;
import com.example.orderservice.entity.Order;
import com.example.orderservice.exception.CustomServiceUnavailableException;
import com.example.orderservice.repository.OrderRepository;
import com.example.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j

public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    private final RestTemplate restTemplate;

    private final DiscoveryClient discoveryClient;

    @Override
    public Order createOrder(OrderRequest request) {

        Double productPrice;
        String productServiceUrl= "http://product-service/api/v1/products/" + request.getProductId();
        try {
//            List<ServiceInstance> instances = discoveryClient.getInstances("product-service");
//            if (instances == null || instances.isEmpty()) {
//                log.error("No product service instances found");
//                throw new RuntimeException("No product service instances found");
//            }
//            ServiceInstance instance = instances.get(0);
//            String baseUrl = instance.getUri().toString();
//            String productServiceUrl = baseUrl + "/api/v1/products" +request.getProductId();
//            log.info("Đang kết nối tới URL động: {} cho sản phẩm ID: {}", productServiceUrl, request.getProductId());

            Map<?, ?> productData = restTemplate.getForObject(productServiceUrl, Map.class);

            if (productData != null && productData.get("price") != null) {
                productPrice = Double.valueOf(productData.get("price").toString());
                log.info("Kết nối thành công. Giá sản phẩm lấy được: {}", productPrice);
            } else {
                throw new RestClientException("Dữ liệu sản phẩm không hợp lệ");
            }

        } catch (RestClientException e) {
            log.error("Kết nối tới Product-Service THẤT BẠI. Lỗi: {}", e.getMessage());
           throw new CustomServiceUnavailableException("Hệ thống đang quá tải. yêu cầu của bạn đã được ghi nhận nhưng chưa thể hoàn tất kiểm tra kho. Vui lòng quay lại sau 1 phút.");

        }

        Double totalAmount = productPrice * request.getQuantity();

        Order order = Order.builder()
                .customerId(request.getCustomerId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .totalAmount(totalAmount)
                .orderDate(LocalDateTime.now())
                .build();

        return orderRepository.save(order);
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại với ID: " + id));
    }
}

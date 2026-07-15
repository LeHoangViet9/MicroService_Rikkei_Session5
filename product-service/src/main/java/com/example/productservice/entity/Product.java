package com.example.productservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long proId;
    @Column(name = "product_name",length = 200,nullable = false)
    private String proName;
    private Double price;
    @Column(length = 100,nullable = false,name = "stock_quantity")
    private Integer stockQuantity;
}

package com.example.productservice.dto.request;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequest {
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String proName;
    @NotNull(message = "Giá không được để trống")
    @Min(value = 0,message = "Giá phải lớn hơn 0")
    private Double price;
    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 0,message = "Số lượng phải lớn hơn 0")
    private Integer stockQuantity;
}

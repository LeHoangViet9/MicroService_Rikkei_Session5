package rikkei.edu.apigateway.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseError {
    private String timestamp;
    private int status;
    private String error;
    private String message;
}

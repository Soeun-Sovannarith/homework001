package org.example.homework001.Dto;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public record ApiResponse<T>(String message, HttpStatus status, T payload, LocalDateTime timestamp) {
    public static <T> ApiResponse<T> of(String message, HttpStatus status, T payload) {
        return new ApiResponse<>(message, status, payload, LocalDateTime.now());
    }
}


/*
This API response in class
@AllArgsConstructor
@Data
public class ApiResponse<T>{
    private final String message;
    private final HttpStatus status;
    private final T payload;
    private final LocalDateTime timestamp;

}

 */

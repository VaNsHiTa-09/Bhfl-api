package com.chitkara.bfhl_api.exception;

import com.chitkara.bfhl_api.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String EMAIL = "vanshita2318.be23@chitkara.edu.in";

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<String> handle(Exception e) {
        return new ApiResponse<>(false, EMAIL, e.getMessage());
    }
}

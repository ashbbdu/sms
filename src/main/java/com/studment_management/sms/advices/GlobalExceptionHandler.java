package com.studment_management.sms.advices;

import com.studment_management.sms.exceptions.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleMethodArgumentNotValidException (MethodArgumentNotValidException e) {
        List<String> errors = e.getAllErrors().stream().map(er -> er.getDefaultMessage()).toList();
        ApiError apiError = ApiError.builder().status(HttpStatus.BAD_REQUEST).message("Invalid Payload").subErrors(errors).build();
//        return new ResponseEntity<>(apiError , HttpStatus.BAD_REQUEST);
        return handleGlobalResponse(apiError , HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<?>> handleDataIntegrityViolationException(
            DataIntegrityViolationException e) {

        ApiError apiError = ApiError.builder()
                .status(HttpStatus.CONFLICT)
                .message("Database constraint violation")
                .subErrors(List.of(e.getMostSpecificCause().getMessage()))
                .build();

        return handleGlobalResponse(apiError , HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFound (ResourceNotFoundException e) {
        String error = e.getMessage();
        ApiError apiError = ApiError.builder().message(error).status(HttpStatus.BAD_REQUEST).build();
//        return new ResponseEntity<>(apiError , HttpStatus.BAD_REQUEST);
        return handleGlobalResponse(apiError , HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<ApiResponse<?>> handleGlobalResponse (ApiError apiError , HttpStatus status) {
        return new ResponseEntity<>(new ApiResponse<>(apiError) , HttpStatus.BAD_REQUEST);
    }

}

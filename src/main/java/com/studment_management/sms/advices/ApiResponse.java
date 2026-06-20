package com.studment_management.sms.advices;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
public class ApiResponse <T> {
    private LocalDateTime timeStamp;
    private String message;
    private Boolean success;
    private ApiError error;
    private T data;


    ApiResponse () {
        this.timeStamp = LocalDateTime.now();
    }

    ApiResponse (T data) {
        this();
        this.message = "Successful Operation";
        this.success = true;
        this.data = data;
    }

    ApiResponse (ApiError error) {
        this();
        this.message = "Something went wrong";
        this.success = false;
        this.error = error;
    }


}

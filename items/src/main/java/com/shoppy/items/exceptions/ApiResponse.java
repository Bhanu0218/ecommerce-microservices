package com.shoppy.items.exceptions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class ApiResponse {

    private LocalDateTime timeStamp;

    private int status;

    private String error;

    private String message;

    private String path;


    public ApiResponse(int value, String name, String message, String requestURI) {
        timeStamp = LocalDateTime.now();
        this.status = value;
        this.error = name;
        this.message = message;
        this.path = requestURI;
    }
}

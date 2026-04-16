package com.example.Week5.exception;

import org.springframework.http.HttpStatus;

public class ResourcesNotFoundException extends AppException {
    public ResourcesNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}

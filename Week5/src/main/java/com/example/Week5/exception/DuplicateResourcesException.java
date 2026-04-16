package com.example.Week5.exception;

import org.springframework.http.HttpStatus;

public class DuplicateResourcesException extends AppException {
    public DuplicateResourcesException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}

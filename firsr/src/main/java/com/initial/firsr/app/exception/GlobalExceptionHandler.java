package com.initial.firsr.app.exception;

import com.initial.firsr.app.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

// CENTRALIZED CLASS FOR EXCEPTION HANDLING IN THE ENTIRE PROJECT

@RestControllerAdvice // Global exception handler that intercepts the exceptions being thrown by the controller
public class GlobalExceptionHandler {

    private final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // EXCEPTION HANDLING METHOD
    @ExceptionHandler({UserNotFoundException.class, IllegalArgumentException.class, NullPointerException.class})
    public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(
//            IllegalArgumentException exception // in case of a single exception u have to name it
            Exception exception
    ){
        logger.error("Error when finding user: ", exception);
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("Timestamp", LocalDateTime.now());
        errorResponse.put("status", HttpStatus.BAD_REQUEST.value());
        errorResponse.put("error", "Bad Request");
        errorResponse.put("message", exception.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Map<String, Object>> handleMethodNotSupported(
            HttpRequestMethodNotSupportedException exception // in case of a single exception u should name it
    ){
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("Timestamp", LocalDateTime.now());
        errorResponse.put("status", HttpStatus.METHOD_NOT_ALLOWED.value());
        errorResponse.put("error", "METHOD_NOT_ALLOWED on this end point");
        errorResponse.put("message", exception.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.METHOD_NOT_ALLOWED);
    }
}

/*
* Response without exception handling
* {
    "timestamp": "2026-02-06T05:52:21.789Z",
    "status": 500,
    "error": "Internal Server Error",
    "path": "/user"
  }
  *
* with exception handling
* {
    "error": "Bad Request",
    "message": "User with Id: 1 doesn't exist",
    "Timestamp": "2026-02-06T11:45:46.076081",
    "status": 400
}
* */

// DIFF B/W RESTCONTROLLERADVICE AND CONTROLLERADVICE IS THT REST RESPONDS WITH JASON ONLY AND CONTROLLERADVICE RESPONDS IN JASON OR HTML
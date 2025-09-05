package com.reatapi.rest.api.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class StudentRestExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<com.reatapi.rest.api.rest.StudentErrorResponse> handleException(com.reatapi.rest.api.rest.StudentNotFoundException ex) {

        com.reatapi.rest.api.rest.StudentErrorResponse error = new com.reatapi.rest.api.rest.StudentErrorResponse();

        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(ex.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<com.reatapi.rest.api.rest.StudentErrorResponse> handleException(Exception e){

        com.reatapi.rest.api.rest.StudentErrorResponse error = new com.reatapi.rest.api.rest.StudentErrorResponse();

        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(e.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}

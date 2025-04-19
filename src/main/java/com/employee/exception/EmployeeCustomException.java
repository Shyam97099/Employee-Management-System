package com.employee.exception;

import org.springframework.http.HttpStatus;

public class EmployeeCustomException extends RuntimeException {
    private final HttpStatus httpStatus;
    public EmployeeCustomException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}

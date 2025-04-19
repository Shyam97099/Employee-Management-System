package com.employee.controller.advice;
import com.employee.exception.EmployeeCustomException;
import com.employee.model.response.ErrorResponse;
import com.employee.model.response.ValidationErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
@RestControllerAdvice
public class EmployeeControllerAdvice {
    @ExceptionHandler(EmployeeCustomException.class)
    public ResponseEntity<ErrorResponse> handleEmployeeCustomException(EmployeeCustomException ex) {
               ErrorResponse errorResponse = new ErrorResponse(
                       ex.getHttpStatus().getReasonPhrase(),
                       ex.getHttpStatus().value(),
                       ex.getMessage(),
                       LocalDateTime.now()
               );
               return new ResponseEntity<>(errorResponse, ex.getHttpStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "An unexpected error occurred",
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<List<ValidationErrorResponse>> handleValidationException(MethodArgumentNotValidException ex) {
    List<ValidationErrorResponse> errors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> new ValidationErrorResponse(
                    error.getField(),
                    error.getDefaultMessage(),
                    error.getCode(),
            "Validation Failed"
            ))
            .collect(Collectors.toList());
    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
}
}

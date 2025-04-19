package com.employee.model.response;
import java.time.LocalDateTime;

public class ErrorResponse {
    private String error;
    private String statusCode;
    private String message;
    private LocalDateTime timestamp;
    public ErrorResponse(String error, int message, String statusCode, LocalDateTime timestamp) {
        this.error = error;
        this.message = String.valueOf(message);
        this.statusCode = statusCode;
        this.timestamp = timestamp;
    }
    public String getError() {return error;}
    public String getStatusCode() {return statusCode;}
    public String getMessage() {return message;}
    public LocalDateTime getTimestamp() {return timestamp;}
    public void setError(String error) {this.error = error;}
    public void setStatusCode(String statusCode) {this.statusCode = statusCode;}
    public void setMessage(String message) {this.message = message;}
    public void setTimestamp(LocalDateTime timestamp) {this.timestamp = timestamp;}

}

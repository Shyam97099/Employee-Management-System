package com.employee.model.response;

public class ValidationErrorResponse {
    private String message;
    private String field;
    private String error;
    private String code;
    public ValidationErrorResponse(String message, String field, String error, String code) {
        this.message = message;
        this.field = field;
        this.error = error;
        this.code = code;
    }
    public String getMessage() {return message;}
    public void setMessage(String message) {this.message = message;}
    public String getField() {return field;}
    public void setField(String field) {this.field = field;}
    public String getError() {return error;}
    public void setError(String error) {this.error = error;}
    public String getCode() {return code;}
    public void setCode(String code) {this.code = code;}

}

package com.wolfftheo.demo.Exceptions;

public class Error {
    private String message;
    private String status;
    private int code;

    public Error(ErrorEnum errorEnum, String message) {
        this.status = errorEnum.getStatus();
        this.code = errorEnum.getCode();
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
 
    public String getStatus() {
        return status;
    }

    public int getCode() {
        return code;
    }
}

package com.wolfftheo.demo.Exceptions;

public class TaskAlreadyFoundException extends RuntimeException {
    private String message;

    public TaskAlreadyFoundException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

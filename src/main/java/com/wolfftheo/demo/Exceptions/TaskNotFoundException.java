package com.wolfftheo.demo.Exceptions;

public class TaskNotFoundException extends RuntimeException {
    private String message;

    public TaskNotFoundException(String message) {
        this.message = message;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

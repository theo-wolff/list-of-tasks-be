package com.wolfftheo.demo.Exceptions;

public class TaskAlreadyCreatedException extends RuntimeException {
    private String message;

    public TaskAlreadyCreatedException(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

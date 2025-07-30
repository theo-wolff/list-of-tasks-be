package com.wolfftheo.demo.Exceptions;

public enum ErrorEnum {
    TASK_NOT_FOUND("TASK_NOT_FOUND", 1001),
    TASK_ALREADY_FOUND("TASK_ALREADY_FOUND", 1002);

    private final String status;
    private final int code;

    ErrorEnum(String status, int code) {
        this.status = status;
        this.code = code;
    }

    public String getStatus() {
        return status;
    }

    public int getCode() {
        return code;
    }
}

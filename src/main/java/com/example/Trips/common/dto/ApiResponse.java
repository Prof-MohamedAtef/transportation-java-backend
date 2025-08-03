package com.example.Trips.common.dto;

import java.util.List;

public class ApiResponse<T> {
    private boolean success;
    private int code;
    private List<T> data;
    private String message;

    // Constructors
    public ApiResponse() {}

    public ApiResponse(boolean success, int code, List<T> data2, String message) {
        this.success = success;
        this.code = code;
        this.data = data2;
        this.message = message;
    }

    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

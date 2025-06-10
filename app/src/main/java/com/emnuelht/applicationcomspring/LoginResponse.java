package com.emnuelht.applicationcomspring;

public class LoginResponse {
    private int status;
    private String token;

    public LoginResponse(int status, String token) {
        this.status = status;
        this.token = token;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}

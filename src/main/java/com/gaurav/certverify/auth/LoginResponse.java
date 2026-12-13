package com.gaurav.certverify.auth;

public class LoginResponse {

    private int token;
    private String name;
    private String email;

    public LoginResponse(int token, String name, String email) {
        this.token = token;
        this.name = name;
        this.email = email;
    }

    public int getToken() {
        return token;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}

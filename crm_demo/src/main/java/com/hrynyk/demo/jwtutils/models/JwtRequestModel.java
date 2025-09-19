package com.hrynyk.demo.jwtutils.models;


import java.io.Serializable;

public class JwtRequestModel implements Serializable {
    private String email;

    public JwtRequestModel(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

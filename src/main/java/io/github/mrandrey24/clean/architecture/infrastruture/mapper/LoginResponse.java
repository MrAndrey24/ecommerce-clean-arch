package io.github.mrandrey24.clean.architecture.infrastruture.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.User;

public class LoginResponse {
    private String token;

    private User authUser;

    private long expiresIn;
    private String errorMessage;

    public LoginResponse(){}

    public LoginResponse(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public User getAuthUser() {
        return authUser;
    }

    public void setAuthUser(User authUser) {
        this.authUser = authUser;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
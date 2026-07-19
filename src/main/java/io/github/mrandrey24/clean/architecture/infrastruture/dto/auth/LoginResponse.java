package io.github.mrandrey24.clean.architecture.infrastruture.dto.auth;

import io.github.mrandrey24.clean.architecture.infrastruture.dto.user.UserResponse;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {
    private String token;
    private UserResponse authUser;
    private long expiresIn;
    private String errorMessage;

    public LoginResponse(){}

    public LoginResponse(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
package io.github.mrandrey24.clean.architecture.infrastruture.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record SignUpRequest(
        @NotBlank String name,
        @NotBlank String lastname,
        @NotBlank @Email String email,
        @NotBlank String password
) {
}

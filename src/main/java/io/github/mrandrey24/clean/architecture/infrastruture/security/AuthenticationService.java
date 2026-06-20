package io.github.mrandrey24.clean.architecture.infrastruture.security;

import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.infrastruture.persistence.adapter.UserRepositoryImpl;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private final UserRepositoryImpl userRepositoryImpl;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UserRepositoryImpl UserRepositoryImpl,
            AuthenticationManager authenticationManager
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepositoryImpl = UserRepositoryImpl;
    }


    public User authenticate(User input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );

        return userRepositoryImpl.findByEmail(input.getEmail())
                .orElseThrow();
    }
}
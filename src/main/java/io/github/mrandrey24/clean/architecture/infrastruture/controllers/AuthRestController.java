package io.github.mrandrey24.clean.architecture.infrastruture.controllers;

import io.github.mrandrey24.clean.architecture.application.repository.role.IRoleRepository;
import io.github.mrandrey24.clean.architecture.application.repository.user.IUserRepository;
import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.LoginRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.LoginResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.SignUpRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.user.UserResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.UserMapper;
import io.github.mrandrey24.clean.architecture.infrastruture.security.AuthenticationService;
import io.github.mrandrey24.clean.architecture.infrastruture.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RequestMapping("/auth")
@RestController
public class AuthRestController {

    private final IUserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final IRoleRepository roleRepository;
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    public AuthRestController(IUserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder, IRoleRepository roleRepository, JwtService jwtService, AuthenticationService authenticationService) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginRequest request) {
        try {
            var authenticatedUser = authenticationService.authenticate(request);

            String jwtToken = jwtService.generateToken(authenticatedUser);
            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setToken(jwtToken);
            loginResponse.setExpiresIn(jwtService.getExpirationTime());

            loginResponse.setAuthUser(new UserResponse(
                    authenticatedUser.getId(),
                    authenticatedUser.getName(),
                    authenticatedUser.getLastname(),
                    authenticatedUser.getRole(),
                    authenticatedUser.getCreatedAt()
            ));

            return ResponseEntity.ok(loginResponse);

        } catch (ResponseStatusException e) {
            return ResponseEntity.status(e.getStatusCode())
                    .body(new LoginResponse(e.getReason()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse("Error: " + e.getMessage()));
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody SignUpRequest request) {
        var user = userMapper.toEntity(request);
        Optional<Role> optionalRole = roleRepository.findByName((RoleEnum.USER));

        if (optionalRole.isEmpty()) {
            return null;
        }

        user.setRole(optionalRole.get());
        Long savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

}
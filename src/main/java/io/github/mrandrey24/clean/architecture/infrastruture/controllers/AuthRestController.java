package io.github.mrandrey24.clean.architecture.infrastruture.controllers;

import io.github.mrandrey24.clean.architecture.application.repository.role.IRoleRepository;
import io.github.mrandrey24.clean.architecture.application.repository.user.IUserRepository;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.LoginRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.LoginResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.SignUpRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.UserMapper;
import io.github.mrandrey24.clean.architecture.infrastruture.security.AuthenticationService;
import io.github.mrandrey24.clean.architecture.infrastruture.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RequestMapping("/auth")
@RestController
public class AuthRestController {

    private final IUserRepository userRepository;
    private final UserMapper userMapper;
    private final IRoleRepository roleRepository;
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    public AuthRestController(IUserRepository userRepository, UserMapper userMapper, IRoleRepository roleRepository, JwtService jwtService, AuthenticationService authenticationService) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.roleRepository = roleRepository;
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody @Valid LoginRequest request) {
        var authenticatedUser = authenticationService.authenticate(request);

        String jwtToken = jwtService.generateToken(authenticatedUser);
        var loginResponse = new LoginResponse(
                jwtToken,
                userMapper.toDTO(authenticatedUser),
                jwtService.getExpirationTime()
        );

        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody @Valid SignUpRequest request) {
        var user = userMapper.toEntity(request);
        var role = roleRepository.findByName(RoleEnum.USER)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Default USER role not found"));

        user.setRole(role);
        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(userMapper.toDTO(user));
    }
}

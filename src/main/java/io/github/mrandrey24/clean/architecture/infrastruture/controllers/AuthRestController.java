package io.github.mrandrey24.clean.architecture.infrastruture.controllers;

import io.github.mrandrey24.clean.architecture.application.repository.role.IRoleRepository;
import io.github.mrandrey24.clean.architecture.application.repository.user.IUserRepository;
import io.github.mrandrey24.clean.architecture.domain.entities.Role;
import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.domain.enums.RoleEnum;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.LoginResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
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
    private final PasswordEncoder passwordEncoder;
    private final IRoleRepository roleRepository;
    private final JwtService jwtService;

    public AuthRestController(IUserRepository userRepository, PasswordEncoder passwordEncoder, IRoleRepository roleRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody User user) {
        try{
            var userEntity = userRepository.findByEmail(user.getEmail())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

            String jwtToken = jwtService.generateToken((UserDetails) userEntity);
            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setToken(jwtToken);
            loginResponse.setExpiresIn(jwtService.getExpirationTime());

            Optional<User> foundedUser = userRepository.findByEmail(user.getEmail());

            foundedUser.ifPresent(loginResponse::setAuthUser);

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
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Optional<Role> optionalRole = roleRepository.findByName((RoleEnum.USER));

        if (optionalRole.isEmpty()) {
            return null;
        }
        user.setRole(optionalRole.get());
        Long savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

}
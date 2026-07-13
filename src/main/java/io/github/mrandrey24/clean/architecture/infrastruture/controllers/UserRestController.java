package io.github.mrandrey24.clean.architecture.infrastruture.controllers;

import io.github.mrandrey24.clean.architecture.application.repository.user.IUserRepository;
import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.common.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/users")
public class UserRestController {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserRestController(IUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<?>  getAllUsers() {
        try {
            return ResponseEntity.status(HttpStatus.OK).body(userRepository.findAll());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @PostMapping
    public Long addUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            userRepository.findById(id);
            return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("User found"));
        }catch (Exception _) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse("User not found"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        try {
            userRepository.updateUser(user);
            return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("User updated"));
        }catch (Exception _) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse("User not found"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("User deleted"));
        }catch (Exception _) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse("User not found"));
        }
    }

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public User authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (User) authentication.getPrincipal();
    }

}
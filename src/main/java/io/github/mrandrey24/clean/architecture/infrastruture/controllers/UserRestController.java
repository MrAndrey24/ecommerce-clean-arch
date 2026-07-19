package io.github.mrandrey24.clean.architecture.infrastruture.controllers;

import io.github.mrandrey24.clean.architecture.application.repository.user.IUserRepository;
import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.common.GenericResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.user.UserRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.user.UserResponse;
import io.github.mrandrey24.clean.architecture.infrastruture.mapper.UserMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
public class UserRestController {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private static final String USER_NOT_FOUNT = "User not found";

    public UserRestController(IUserRepository userRepository, PasswordEncoder passwordEncoder, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN_ROLE')")
    public ResponseEntity<GenericResponse> getAllUsers() {
        try {
            List<UserResponse> users = userMapper.toDTOList(userRepository.findAll());
            return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(users));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<GenericResponse> addUser(@RequestBody UserRequest userRequest) {
        try {
            var user = userMapper.toEntity(userRequest);
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            Long savedUserId = userRepository.save(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(new GenericResponse(savedUserId));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericResponse> getUserById(@PathVariable Long id) {
        try {
            var userOpt = userRepository.findById(id);
            if (userOpt.isPresent()) {
                var userResponse = userMapper.toDTO(userOpt.get());
                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(userResponse));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse(USER_NOT_FOUNT));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<GenericResponse> updateUser(@PathVariable Long id, @RequestBody UserRequest userRequest) {
        try {
            if (userRepository.findById(id).isPresent()) {
                var user = userMapper.toEntity(userRequest, id);
                if (user.getPassword() != null) {
                    user.setPassword(passwordEncoder.encode(user.getPassword()));
                }
                userRepository.updateUser(user);
                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("User updated"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse(USER_NOT_FOUNT));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GenericResponse> deleteUser(@PathVariable Long id) {
        try {
            if (userRepository.findById(id).isPresent()) {
                userRepository.deleteById(id);
                return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse("User deleted"));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponse(USER_NOT_FOUNT));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(e.getMessage()));
        }
    }

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<GenericResponse> authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = (User) authentication.getPrincipal();
        return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(userMapper.toDTO(currentUser)));
    }
}
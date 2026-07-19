package io.github.mrandrey24.clean.architecture.infrastruture.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.SignUpRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.user.UserRequest;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.user.UserResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserMapper {

    // DTO to Entity (from SignUpRequest)
    public User toEntity(SignUpRequest request) {
        var user = new User();
        user.setName(request.name());
        user.setLastname(request.lastname());
        user.setEmail(request.email());
        user.setPassword(request.password());

        return user;
    }

    // DTO to Entity (from UserRequest)
    public User toEntity(UserRequest request) {
        var user = new User();
        user.setName(request.name());
        user.setLastname(request.lastname());
        user.setEmail(request.email());
        user.setPassword(request.password());

        return user;
    }

    // DTO to Entity with ID (for updates)
    public User toEntity(UserRequest request, Long id) {
        var user = toEntity(request);
        user.setId(id);
        return user;
    }

    // Entity to DTO
    public UserResponse toDTO(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getLastname(),
                user.getRole(),
                user.getCreatedAt()
        );
    }

    // List of Entity to List of DTO
    public List<UserResponse> toDTOList(List<User> users) {
        return users.stream()
                .map(this::toDTO)
                .toList();
    }
}

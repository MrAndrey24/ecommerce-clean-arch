package io.github.mrandrey24.clean.architecture.infrastruture.mapper;

import io.github.mrandrey24.clean.architecture.domain.entities.User;
import io.github.mrandrey24.clean.architecture.infrastruture.dto.auth.SignUpRequest;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // DTO to Entity
    public User toEntity(SignUpRequest request) {
        var user = new User();
        user.setName(request.name());
        user.setLastname(request.lastname());
        user.setEmail(request.email());
        user.setPassword(request.password());

        return user;
    }


}

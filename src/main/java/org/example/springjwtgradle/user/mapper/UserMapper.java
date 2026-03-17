package org.example.springjwtgradle.user.mapper;

import org.example.springjwtgradle.user.application.dto.UserResponse;
import org.example.springjwtgradle.user.domain.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toUserResponse(User user);
}

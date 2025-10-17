package com.timo.store.mappers;

import com.timo.store.dtos.RegisterUserRequest;
import com.timo.store.dtos.UpdateUserRequest;
import com.timo.store.dtos.UserDto;
import com.timo.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
    void update(UpdateUserRequest request, @MappingTarget User user);
}

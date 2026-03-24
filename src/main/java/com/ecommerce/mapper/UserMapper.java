package com.ecommerce.mapper;

import com.ecommerce.dto.UserRequestDTO;
import com.ecommerce.dto.UserResponseDTO;
import com.ecommerce.entity.User;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public interface UserMapper {

    UserResponseDTO toDTO (User user);
    User toEntity (UserRequestDTO userRequestDTO);
}

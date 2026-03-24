package com.ecommerce.service.interf;

import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.dto.UserRequestDTO;
import com.ecommerce.dto.UserResponseDTO;

import java.util.List;

public interface UserInterface {

    UserResponseDTO createUser(UserRequestDTO userRequestDTO);
    UserResponseDTO editUser(long id, UserRequestDTO userRequestDTO);
    void deleteUser(Long id);
    List<UserResponseDTO> listUsers();
    UserResponseDTO getUserById(Long id);

}

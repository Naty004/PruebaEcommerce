package com.ecommerce.controller;

import com.ecommerce.dto.UserRequestDTO;
import com.ecommerce.dto.UserResponseDTO;
import com.ecommerce.service.interf.UserInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
@Tag(name = "User Controller", description = "Endpoints for managing users")
public class UserController {

    private final UserInterface userInterface;

    @Operation(summary = "Listar todos los usuarios", description = "Devuelve una lista de todos los usuarios")
    @GetMapping("/all")
    public List<UserResponseDTO> listUsers()
    {
        return userInterface.listUsers();
    }

    @Operation(summary = "Crear un nuevo usuario", description = "Crea un nuevo usuario con los datos proporcionados")
    @PostMapping("/create")
    public UserResponseDTO createUser(@RequestBody UserRequestDTO userRequestDTO)
    {
        return userInterface.createUser(userRequestDTO);
    }

    @Operation(summary = "Editar un usuario existente", description = "Edita un usuario existente con los datos proporcionados")
    @PatchMapping("/edit/{id}")
    public UserResponseDTO editUser(@PathVariable Long id, @RequestBody UserRequestDTO userRequestDTO)
    {
        return userInterface.editUser(id, userRequestDTO);
    }

    @Operation(summary = "Eliminar un usuario", description = "Elimina un usuario por su ID")
    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id)
    {
        userInterface.deleteUser(id);
    }

    @Operation(summary = "Buscar un usuario por ID", description = "Devuelve un usuario por su ID")
    @GetMapping("/search/{id}")
    public UserResponseDTO searchUserById(@PathVariable Long id)
    {
        return userInterface.getUserById(id);
    }
}

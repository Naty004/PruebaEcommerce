package com.ecommerce.controller;

import com.ecommerce.dto.ItemsRequestDTO;
import com.ecommerce.dto.ItemsResponseDTO;
import com.ecommerce.service.interf.ItemsInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/items")
@Tag(name="Controlador de Items", description = "Endpoints para gestionar los items de las ordenes")
public class ItemsController {

    private final ItemsInterface itemsInterface;

    @Operation(summary = "Obtener todos los items", description = "Devuelve una lista de todos los items registrados en el sistema")
    @GetMapping("/all")
    public List<ItemsResponseDTO> getAllItems() {
        return itemsInterface.getAllItems();
    }

    @Operation(summary = "Crear un nuevo item", description = "Permite crear un nuevo item asociado a una orden y un producto específico")
    @PostMapping("/create")
    public ItemsResponseDTO createItem(@RequestBody ItemsRequestDTO itemsRequestDTO)
    {
        return itemsInterface.addItem(itemsRequestDTO);
    }

    @Operation(summary = "Editar un item existente", description = "Permite modificar los detalles de un item existente, como la cantidad o el producto asociado")
    @PatchMapping("/edit/{id}")
    public ItemsResponseDTO editItem(@PathVariable Long id, @RequestBody ItemsRequestDTO itemsRequestDTO)
    {
        return itemsInterface.editItem(id, itemsRequestDTO);
    }

    @Operation(summary = "Eliminar un item", description = "Permite eliminar un item específico de una orden, actualizando el stock del producto asociado")
    @DeleteMapping("/delete/{id}")
    public void deleteItem(@PathVariable Long id)
    {
        itemsInterface.deleteItem(id);
    }

    @Operation(summary = "Buscar item por ID", description = "Permite buscar un item específico utilizando su ID único")
    @GetMapping("/search/{id}")
    public ItemsResponseDTO searchItemsById(@PathVariable Long id)
    {
        return itemsInterface.getItemById(id);
    }

    @Operation(summary = "Buscar items por orden", description = "Permite obtener una lista de items asociados a una orden específica utilizando el ID de la orden")
    @GetMapping("/order/{id}")
    public List<ItemsResponseDTO> searchItemsByOrder(@PathVariable Long id)
    {
        return itemsInterface.getItemsByOrder(id);
    }
}

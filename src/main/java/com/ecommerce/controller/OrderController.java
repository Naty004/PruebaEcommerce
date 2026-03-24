package com.ecommerce.controller;

import com.ecommerce.dto.OrderRequestDTO;
import com.ecommerce.dto.OrderResponseDTO;
import com.ecommerce.service.interf.OrderInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
@Tag(name="Controllador de ordenes", description = "Contiene los endpoints para gestionar las ordenes")
public class OrderController {
    private final OrderInterface orderInterface;

    @Operation(summary = "Listar ordenes", description = "Endpoint para listar todas las ordenes")
    @GetMapping("/all")
    public List<OrderResponseDTO> listOrders() {
        return orderInterface.listOrders();
    }

    @Operation(summary = "Crear orden", description = "Endpoint para crear una nueva orden")
    @PostMapping("/create")
    public OrderResponseDTO createOrder(@RequestBody OrderRequestDTO orderRequestDTO)
    {
        return orderInterface.addOrder(orderRequestDTO);
    }

    @Operation(summary = "Editar orden", description = "Endpoint para editar una orden existente")
    @PatchMapping("/edit/{id}")
    public OrderResponseDTO editOder(@PathVariable Long id, @RequestBody OrderRequestDTO orderRequestDTO)
    {
    return orderInterface.editOrder(id, orderRequestDTO);
    }

    @Operation(summary = "Eliminar orden", description = "Endpoint para eliminar una orden por su id")
    @DeleteMapping("/delete/{id}")
    public void deleteOrder(@PathVariable Long id)
    {
        orderInterface.deleteOrder(id);
    }

    @Operation(summary = "Buscar orden por id", description = "Endpoint para buscar una orden por su id")
    @GetMapping("/search/{id}")
    public OrderResponseDTO getOrderById(@PathVariable Long id)
    {
        return orderInterface.getOrderById(id);
    }

    @Operation(summary = "Buscar ordenes por usuario", description = "Endpoint para buscar las ordenes de un usuario por su id")
    @GetMapping("/user/{id}")
    public List<OrderResponseDTO> getOrdersByUser(@PathVariable Long id)
    {
        return orderInterface.getOrderByUserId(id);
    }
}

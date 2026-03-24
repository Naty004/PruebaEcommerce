package com.ecommerce.controller;

import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.service.interf.ProductInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product")
@Tag(name = "Controlador de productos", description = "Endpoints para gestionar productos")
public class ProductController {

    private final ProductInterface productInterface;

    @Operation(summary = "Obtener todos los productos", description = "Devuelve una lista de todos los productos disponibles")
    @GetMapping("/all")
    public List<ProductResponseDTO> getAllProducts()
    {
        return productInterface.listProduct();
    }

    @Operation(summary = "Crear un nuevo producto", description = "Permite crear un nuevo producto proporcionando los detalles necesarios")
    @PostMapping("/create")
    public ProductResponseDTO createProduct(@RequestBody ProductRequestDTO productRequestDTO)
    {
        return productInterface.createProduct(productRequestDTO);
    }

    @Operation(summary = "Editar un producto existente", description = "Permite editar los detalles de un producto existente utilizando su ID")
    @PatchMapping("/edit/{id}")
    public ProductResponseDTO editProduct(@PathVariable Long id, @RequestBody ProductRequestDTO productRequestDTO)
    {
        return productInterface.editProduct(id, productRequestDTO);
    }

    @Operation(summary = "Eliminar un producto", description = "Permite eliminar un producto existente utilizando su ID")
    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable Long id)
    {
        productInterface.deleteProduct(id);
    }

    @Operation(summary = "Buscar un producto por ID", description = "Permite buscar un producto específico utilizando su ID")
    @GetMapping("/search/{id}")
    public ProductResponseDTO searchProductById(@PathVariable Long id)
    {
        return productInterface.getProductById(id);
    }

}

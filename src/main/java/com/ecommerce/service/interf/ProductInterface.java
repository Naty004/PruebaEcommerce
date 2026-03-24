package com.ecommerce.service.interf;

import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;

import java.util.List;

public interface ProductInterface {
    ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);
    ProductResponseDTO editProduct(Long id, ProductRequestDTO productRequestDTO);
    void deleteProduct(Long id);
    List<ProductResponseDTO> listProduct();
    ProductResponseDTO getProductById(Long id);

}

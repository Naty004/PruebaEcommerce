package com.ecommerce.service.impl;

import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.entity.Product;
import com.ecommerce.mapper.ProductMapper;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.interf.ProductInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductImplements implements ProductInterface {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
       Product product = productMapper.toEntity(productRequestDTO);
       Product productSaved = productRepository.save(product);
       return productMapper.toDTO(productSaved);
    }

    @Override
    @Transactional
    public ProductResponseDTO editProduct(Long id, ProductRequestDTO productRequestDTO) {
        Product product = productRepository.findById(id).orElse(null);
        if(product == null) {
            throw new RuntimeException("Producto no encontrado");
        }

        else{
            if (!productRequestDTO.getName().equals(product.getName()) && !productRequestDTO.getName().isEmpty()) {
                product.setName(productRequestDTO.getName());
            }

            if ((productRequestDTO.getPrice() != product.getPrice()) && productRequestDTO.getPrice() != 0) {
                product.setPrice(productRequestDTO.getPrice());
            }

            if ((productRequestDTO.getStock() != product.getStock()) && productRequestDTO.getStock() != 0) {
                product.setStock(productRequestDTO.getStock());
            }
        }
        Product productSaved = productRepository.save(product);

        return productMapper.toDTO(productSaved);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
    Product product = productRepository.findById(id).orElse(null);
    if (product == null)
    {
        throw new RuntimeException("Producto no encontrado");
    }
    else
    {
    productRepository.delete(product);}
    }

    @Override
    public List<ProductResponseDTO> listProduct() {
        return productRepository.findAll().stream()
                .map(productMapper::toDTO)
                .toList();
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        return productMapper.toDTO(product);
    }
}

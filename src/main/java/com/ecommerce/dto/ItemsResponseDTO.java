package com.ecommerce.dto;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ItemsResponseDTO {

    private long id;

    private Order order;

    private ProductResponseDTO product;

    private long quantity;

    private float price;


}

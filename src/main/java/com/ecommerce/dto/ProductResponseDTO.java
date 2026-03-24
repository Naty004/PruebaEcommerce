package com.ecommerce.dto;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ProductResponseDTO {

    private long id;

    private String name;

    private float price;

    private long stock;
}

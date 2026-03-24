package com.ecommerce.dto;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductRequestDTO {

    private String name;

    private float price;

    private long stock;
}

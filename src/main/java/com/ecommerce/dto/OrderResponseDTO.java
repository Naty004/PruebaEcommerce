package com.ecommerce.dto;

import lombok.*;

import java.util.Date;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class OrderResponseDTO {

    private long id;

    private UserResponseDTO user;

    private float total;

    private char status;

    private Date createdAt;
}

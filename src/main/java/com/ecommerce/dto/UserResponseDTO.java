package com.ecommerce.dto;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class UserResponseDTO {

    private long id;

    String name;

    String email;
}

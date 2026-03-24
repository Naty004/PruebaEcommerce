package com.ecommerce.dto;

import com.ecommerce.entity.User;
import lombok.*;

import java.util.Date;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderRequestDTO {

    private long userId;

    private float total;

    private char status;

    private Date createdAt;

}

package com.ecommerce.dto;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.Product;
import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ItemsRequestDTO {

    private long orderId;

    private long productId;

    private long quantity;

}

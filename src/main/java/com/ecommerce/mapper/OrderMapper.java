package com.ecommerce.mapper;

import com.ecommerce.dto.OrderRequestDTO;
import com.ecommerce.dto.OrderResponseDTO;
import com.ecommerce.entity.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderResponseDTO toDTO (Order order);
    Order toEntity (OrderRequestDTO orderRequestDTO);
}

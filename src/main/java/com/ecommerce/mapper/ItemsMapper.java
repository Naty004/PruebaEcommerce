package com.ecommerce.mapper;

import com.ecommerce.dto.ItemsRequestDTO;
import com.ecommerce.dto.ItemsResponseDTO;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItems;
import org.mapstruct.Mapper;

@Mapper (componentModel = "spring")
public interface ItemsMapper {

    ItemsResponseDTO toDTO (OrderItems orderItems);
    OrderItems toEntity(ItemsRequestDTO itemsRequestDTO);
}

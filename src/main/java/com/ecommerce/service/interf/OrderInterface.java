package com.ecommerce.service.interf;

import com.ecommerce.dto.OrderRequestDTO;
import com.ecommerce.dto.OrderResponseDTO;
import com.ecommerce.entity.Order;

import java.util.List;

public interface OrderInterface {
    OrderResponseDTO addOrder(OrderRequestDTO orderRequestDTO);
    OrderResponseDTO editOrder(Long id, OrderRequestDTO orderRequestDTO);
    void deleteOrder(Long id);
    List<OrderResponseDTO> listOrders();
    OrderResponseDTO getOrderById(Long id);
    List<OrderResponseDTO> getOrderByUserId(Long id);
}

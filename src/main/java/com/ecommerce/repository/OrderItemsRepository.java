package com.ecommerce.repository;

import com.ecommerce.dto.ItemsResponseDTO;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemsRepository extends JpaRepository<OrderItems, Long> {
    List<OrderItems> findOrderItemsByOrder(Order order);
}

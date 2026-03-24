package com.ecommerce.service.impl;

import com.ecommerce.dto.OrderRequestDTO;
import com.ecommerce.dto.OrderResponseDTO;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.User;
import com.ecommerce.mapper.OrderMapper;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.interf.OrderInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderImplements implements OrderInterface {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final UserRepository userRepository;

    public OrderResponseDTO addOrder(OrderRequestDTO orderRequestDTO) {

        Order order = orderMapper.toEntity(orderRequestDTO);
        User user = userRepository.findById(orderRequestDTO.getUserId()).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        order.setUser(user);
        Order savedOrder = orderRepository.save(order);

        return orderMapper.toDTO(savedOrder);
    }

    @Override
    @Transactional
    public OrderResponseDTO editOrder(Long id, OrderRequestDTO orderRequestDTO) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        if (orderRequestDTO.getStatus() != order.getStatus()) {
            order.setStatus(orderRequestDTO.getStatus());
        }

        if (Float.compare(orderRequestDTO.getTotal(), order.getTotal()) != 0) {
            order.setTotal(orderRequestDTO.getTotal());
        }

        if (order.getUser() == null || order.getUser().getId() != orderRequestDTO.getUserId()) {

            User user = userRepository.findById(orderRequestDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

            order.setUser(user);
        }

        orderRepository.save(order);

        return orderMapper.toDTO(order);
    }

    @Override
    @Transactional
    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id).orElse(null);
        if(order == null)
        {
            throw new RuntimeException("Orden no encontrada");
        }
        else {
        orderRepository.delete(order); }
    }

    @Override
    public List<OrderResponseDTO> listOrders() {
        return orderRepository.findAll().stream()
                    .map(orderMapper::toDTO)
                    .toList();
    }

    @Override
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id).orElse(null);
        return orderMapper.toDTO(order);
    }

    @Override
    public List<OrderResponseDTO> getOrderByUserId(Long id) {
        User user = userRepository.findById(id).orElse(null);
         return orderRepository.getOrderByUser(user).stream()
                    .map(orderMapper::toDTO)
                    .toList();
    }
}

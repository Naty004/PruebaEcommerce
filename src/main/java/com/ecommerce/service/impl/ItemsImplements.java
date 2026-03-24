package com.ecommerce.service.impl;

import com.ecommerce.dto.ItemsRequestDTO;
import com.ecommerce.dto.ItemsResponseDTO;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItems;
import com.ecommerce.entity.Product;
import com.ecommerce.mapper.ItemsMapper;
import com.ecommerce.repository.OrderItemsRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.interf.ItemsInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemsImplements implements ItemsInterface {

    private final OrderItemsRepository orderItemsRepository;
    private final ItemsMapper itemsMapper;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public ItemsResponseDTO addItem(ItemsRequestDTO itemsRequestDTO) {

        Order order = orderRepository.findById(itemsRequestDTO.getOrderId())
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        Product product = productRepository.findById(itemsRequestDTO.getProductId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        OrderItems item = itemsMapper.toEntity(itemsRequestDTO);
        item.setOrder(order);
        item.setProduct(product);

        if (item.getQuantity() > product.getStock()) {
            throw new RuntimeException("La cantidad debe ser menor");
        }

        item.setPrice(product.getPrice());
        product.setStock(product.getStock() - item.getQuantity());
        order.setTotal((order.getTotal() + item.getQuantity() * product.getPrice()));

        orderItemsRepository.save(item);
        orderRepository.save(order);

        return itemsMapper.toDTO(item);
    }

    @Override
    @Transactional
    public void deleteItem(Long id) {
        OrderItems item = orderItemsRepository.findById(id).orElse(null);
        Order oder = orderRepository.findById(item.getOrder().getId()).orElse(null);
         oder.setTotal(oder.getTotal() - (item.getQuantity() * item.getPrice()));
         orderRepository.save(oder);
        if(item == null)
        {
            throw new RuntimeException("Item no encontrado");
        }
        else {
            item.getProduct().setStock(item.getProduct().getStock() + item.getQuantity());
            orderItemsRepository.delete(item);
        }

    }

    @Override
    @Transactional
    public ItemsResponseDTO editItem(Long id, ItemsRequestDTO itemsRequestDTO) {

        OrderItems item = orderItemsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el item"));

        Order order = orderRepository.findById(item.getOrder().getId())
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        long oldQuantity = item.getQuantity();
        float oldPrice = item.getPrice();

        Product oldProduct = item.getProduct();

        if (oldProduct.getId() != itemsRequestDTO.getProductId()) {

            Product newProduct = productRepository.findById(itemsRequestDTO.getProductId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            oldProduct.setStock(oldProduct.getStock() + oldQuantity);

            if (itemsRequestDTO.getQuantity() > newProduct.getStock()) {
                throw new RuntimeException("Stock insuficiente");
            }

            newProduct.setStock(newProduct.getStock() - itemsRequestDTO.getQuantity());

            item.setProduct(newProduct);
            item.setQuantity(itemsRequestDTO.getQuantity());
            item.setPrice(newProduct.getPrice());

        } else if (item.getQuantity() != itemsRequestDTO.getQuantity()) {

            Product product = item.getProduct();

            if (itemsRequestDTO.getQuantity() > product.getStock() + oldQuantity) {
                throw new RuntimeException("Stock insuficiente");
            }

            product.setStock(product.getStock() + oldQuantity - itemsRequestDTO.getQuantity());
            item.setQuantity(itemsRequestDTO.getQuantity());
        }

        float newPrice = item.getPrice();

        order.setTotal(
                order.getTotal() - (oldQuantity * oldPrice)  + (item.getQuantity() * newPrice)
        );

        orderItemsRepository.save(item);
        orderRepository.save(order);

        return itemsMapper.toDTO(item);
    }

    @Override
    public List<ItemsResponseDTO> getAllItems() {
        return orderItemsRepository.findAll().stream()
                .map(itemsMapper::toDTO)
                .toList();
    }

    @Override
    public ItemsResponseDTO getItemById(Long id) {
        OrderItems item = orderItemsRepository.findById(id).orElse(null);
        if(item == null)        {
            throw new RuntimeException("No se encontro el item");
        }
        else {
            return itemsMapper.toDTO(item);
        }}

    @Override
    public List<ItemsResponseDTO> getItemsByOrder(Long id) {
        Order order = orderRepository.findById(id).orElse(null);
        if(order == null){
            throw new RuntimeException("No se encontro la orden");
        }
        else {
            return orderItemsRepository.findOrderItemsByOrder(order).stream()
                    .map(itemsMapper::toDTO)
                    .toList();
        }
    }
}

package com.ecommerce.service.interf;

import com.ecommerce.dto.ItemsRequestDTO;
import com.ecommerce.dto.ItemsResponseDTO;

import java.util.List;

public interface ItemsInterface {

    ItemsResponseDTO addItem(ItemsRequestDTO itemsRequestDTO);
    void deleteItem(Long id);
    ItemsResponseDTO editItem(Long id, ItemsRequestDTO itemsRequestDTO);
    List<ItemsResponseDTO> getAllItems();
    ItemsResponseDTO getItemById(Long id);
    List<ItemsResponseDTO> getItemsByOrder(Long id);
}

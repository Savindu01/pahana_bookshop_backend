package com.PahanaEdu.pos.service;

import com.PahanaEdu.pos.dto.ItemDto;

import java.util.List;

public interface ItemService {
    public String saveItem(ItemDto itemDto);

    public String updateItem(ItemDto itemDto);

    ItemDto getItemById(int itemId);

    List<ItemDto> getAllItems();

    String deleteItem(int itemId);
}

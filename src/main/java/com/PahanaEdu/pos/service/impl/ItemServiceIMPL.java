package com.PahanaEdu.pos.service.impl;



import com.PahanaEdu.pos.dto.ItemDto;
import com.PahanaEdu.pos.entity.Item;
import com.PahanaEdu.pos.repo.ItemRepo;
import com.PahanaEdu.pos.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class ItemServiceIMPL implements ItemService {

    @Autowired
    private ItemRepo itemRepo;

    @Override
    public String saveItem(ItemDto itemDto) {
        Item item=new Item(
                itemDto.getItemCode(),
                itemDto.getItemName(),
                itemDto.getDescription(),
                itemDto.getItemPrice(),
                itemDto.getQuantity()
        );
        itemRepo.save(item);
        return "saved";
    }

    @Override
    public String updateItem(ItemDto itemDto) {
        if(itemRepo.existsById(itemDto.getItemId())){
            Item item=itemRepo.getReferenceById(itemDto.getItemId());
            item.setItemCode(itemDto.getItemCode());
            item.setItemName(itemDto.getItemName());
            item.setItemPrice(itemDto.getItemPrice());
            item.setDescription(itemDto.getDescription());
            item.setQuantity(itemDto.getQuantity());

            itemRepo.save(item);
            return itemDto.getItemName() + "Updated Successful";

        }else{
            throw new RuntimeException("no data found for that id");

        }
    }

    @Override
    public ItemDto getItemById(int itemId) {
        if(itemRepo.existsById(itemId)){
            Item item=itemRepo.getReferenceById(itemId);
            ItemDto itemDto=new ItemDto(
                    item.getItemId(),
                    item.getItemCode(),
                    item.getItemName(),
                    item.getDescription(),
                    item.getItemPrice(),
                    item.getQuantity()
            );
            return itemDto;
        }else{
            throw new RuntimeException("no item");
        }
    }

    @Override
    public List<ItemDto> getAllItems() {
        List<Item>getAllItems=itemRepo.findAll();
        List<ItemDto>itemDtoList=new ArrayList<>();

        for (Item item : getAllItems)
        {
            ItemDto itemDto=new ItemDto(
                    item.getItemId(),
                    item.getItemCode(),
                    item.getItemName(),
                    item.getDescription(),
                    item.getItemPrice(),
                    item.getQuantity()
            );
            itemDtoList.add(itemDto);
        }

        return itemDtoList;
    }

    @Override
    public String deleteItem(int itemId) {
        if(itemRepo.existsById(itemId)) {
            itemRepo.deleteById(itemId);
            return "Deleted";

        }else{
            throw new RuntimeException("No item found");
        }
    }
}

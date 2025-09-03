package com.PahanaEdu.pos.controller;


import com.PahanaEdu.pos.dto.CustomerDto;
import com.PahanaEdu.pos.dto.ItemDto;
import com.PahanaEdu.pos.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/item")
@CrossOrigin
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping("/save")
    public String saveItem(@RequestBody ItemDto itemDto) {
        itemService.saveItem(itemDto);
        return "saved";
    }

    @PutMapping("/update")
    public String updateItem(@RequestBody ItemDto itemDto) {
        itemService.updateItem(itemDto);
        return "update";
    }


    @GetMapping(
            path = "/get-by-id",
            params="id"
    )
    public ItemDto getItemById(@RequestParam(value = "id") int itemId){
        ItemDto itemDto=itemService.getItemById(itemId);
        return itemDto;
    }

    @GetMapping(
            path="/get-all-items"
    )
    public List<ItemDto> getAllItems(){
        List<ItemDto> allItems = itemService.getAllItems();
        return allItems;
    }

    @DeleteMapping(
            path="delete-item/{id}"
    )
    public String deleteItem(@PathVariable(value = "id") int itemId){
        String deleted = itemService.deleteItem(itemId);
        return deleted;
    }



}

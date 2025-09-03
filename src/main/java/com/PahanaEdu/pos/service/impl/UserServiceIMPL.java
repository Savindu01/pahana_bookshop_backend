/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.PahanaEdu.pos.service.impl;

import com.PahanaEdu.pos.dto.UserDto;
import com.PahanaEdu.pos.entity.User;
import com.PahanaEdu.pos.repo.UserRepo;
import com.PahanaEdu.pos.service.UserService;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *
 * @author HP
 */
@Service
public class UserServiceIMPL implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public String register(UserDto userDto) {
        BCryptPasswordEncoder encode = new BCryptPasswordEncoder();
        String hashedPassword = encode.encode(userDto.getUserPassword());
        User user = new User(
                userDto.getUserName(),
                hashedPassword,
                userDto.getRole(),
                userDto.getUserEmail());
        userRepo.save(user);
        return "saved";
    }

//    @Override
//    public String saveItem(ItemDto itemDto) {
//        Item item=new Item(
//                itemDto.getItemId(),
//                itemDto.getItemCode(),
//                itemDto.getItemName(),
//                itemDto.getDescription(),
//                itemDto.getItemPrice(),
//                itemDto.getQuantity()
//        );
//        itemRepo.save(item);
//        return "saved";
//    }
    @Override
    public User login(String userName, String userPassword, String role) {
        Optional<User> optionalUser = userRepo.findByUserName(userName);

        User user = optionalUser.get();

        BCryptPasswordEncoder encode = new BCryptPasswordEncoder();
        if (encode.matches(userPassword, user.getUser_password())
                && user.getRole().equalsIgnoreCase(role)) {

            return user;
        } else {
            return null;
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.PahanaEdu.pos.service;

import com.PahanaEdu.pos.dto.UserDto;
import com.PahanaEdu.pos.entity.User;
import java.util.Optional;

/**
 *
 * @author HP
 */
public interface UserService {
    
    public User login(String userName,String userPassword, String role);
    public String register(UserDto userDto);
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.PahanaEdu.pos.controller;

import com.PahanaEdu.pos.dto.UserDto;
import com.PahanaEdu.pos.entity.User;
import com.PahanaEdu.pos.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author HP
 */
@RestController
@CrossOrigin
@RequestMapping("api/v1/user")
public class UserController {

    @Autowired
    UserService userServie;

    @GetMapping("/login")
    public User login(@RequestParam String username,
            @RequestParam String password, @RequestParam String role) {
        return userServie.login(username, password, role);
    }

    @PostMapping("/regiter")
    public String register(@RequestBody UserDto userDto) {
        return userServie.register(userDto);
    }

}

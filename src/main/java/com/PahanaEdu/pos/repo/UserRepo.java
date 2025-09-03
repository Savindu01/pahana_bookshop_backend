/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.PahanaEdu.pos.repo;

import com.PahanaEdu.pos.dto.UserDto;
import com.PahanaEdu.pos.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

/**
 *
 * @author HP
 */


@Repository
@EnableJpaRepositories
public interface UserRepo extends JpaRepository<User, Integer>{
    public Optional<User> findByUserName(String userName);
    
}

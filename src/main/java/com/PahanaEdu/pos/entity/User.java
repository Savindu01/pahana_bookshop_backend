/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.PahanaEdu.pos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author HP
 */

@Entity
@Table (name="User")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", length =45)
    private int userId;

    @Column(name = "user_name", length =1000)
    private String userName;

    @Column(name = "user_password", length =1000)
    private String userPassword;
    
    @Column(name = "role",length = 100)
    private String role;
    
    @Column(name = "user_email",length=1000)
    private String userEmail;
    
     public User() {
    }
    
    public User(String userName,String userPassword,String role,String userEmail){
        this.userName = userName;
        this.userPassword = userPassword;
        this.role = role; 
        this.userEmail = userEmail;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUser_password() {
        return userPassword;
    }

    public void setUser_password(String user_password) {
        this.userPassword = user_password;
    }

    @Override
    public String toString() {
        return "UserDto{" + "userName=" + userName + ", userPassword=" + userPassword + ", userEmail=" + userEmail + ", role=" + role + '}';
    }
           
}

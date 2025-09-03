/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.PahanaEdu.pos.dto;

/**
 *
 * @author HP
 */
public class UserDto {

    private String userName;
    private String userPassword;
    private String userEmail;
    private String role;

    public UserDto(String userName, String userPassword, String role,String userEmail) {
        this.userName = userName;
        this.userPassword = userPassword;
        this.role = role;
        this.userEmail = userEmail;
    }

    public String getUserEmail() {
        return userEmail;
    }

//    public int getUserId() {
//        return userId;
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

//    }
    public String getUserName() {
        return userName;
    }

//    public void setUserId(int userId) {
//        this.userId = userId;
//    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public String getRole() {
        return role;
    }

//    @Override
//    public String toString() {
//        return "UserDto{" + ", userName=" + userName + ", userPassword=" + userPassword + ", role=" + role + '}';
//    }

    @Override
    public String toString() {
        return "UserDto{" + "userName=" + userName + ", userPassword=" + userPassword + ", userEmail=" + userEmail + ", role=" + role + '}';
    }

}

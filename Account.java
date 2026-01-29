/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject16;

/**
 *
 * @author Admin
 */
public abstract class Account {
      protected String username; // Thuộc tính: Lưu định danh duy nhất

    public Account(String username) { this.username = username; }

    // Phương thức getRole(): Để lớp con ghi đè vai trò cụ thể
    public abstract String getRole(); 
}



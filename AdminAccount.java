/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject16;

/**
 *
 * @author Admin
 */
public class AdminAccount extends Account {
     public AdminAccount(String name) { super(name); }
    @Override
    public String getRole() { return "ADMIN"; } // Trả về "ADMIN"
}


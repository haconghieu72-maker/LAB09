/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject16;

/**
 *
 * @author Admin
 */
public abstract class LoginMethod {
    
    protected String userId; // Thuộc tính: Xác định người đăng nhập

    public LoginMethod(String userId) { this.userId = userId; }

    // Phương thức login(): Thực hiện hành vi đăng nhập đa hình
    public abstract void login();
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject16;

/**
 *
 * @author Admin
 */
public class GoogleLogin extends LoginMethod {
  public GoogleLogin(String id) { super(id); }
    @Override
    public void login() { System.out.println("\nDang nhap bang Google cho ID: " + userId); }
}

   
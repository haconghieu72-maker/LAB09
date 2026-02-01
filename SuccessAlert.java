/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class SuccessAlert extends SystemAlert {
     public SuccessAlert(String msg) { super(msg); }
    @Override
    public void show() {
        System.out.println("--- THANH CONG ---");
        System.out.println("Thong bao: " + message);
        System.out.println("------------------");
    }
    
}

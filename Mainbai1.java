/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject16;

/**
 *
 * @author Admin
 */
public class Mainbai1 {
     public static void main(String[] args) {
        
        // --- Bài 1 ---
        System.out.println("=== BAI 1: TAI KHOAN ===");
        Account acc1 = new AdminAccount("boss_haiduong");
        Account acc2 = new StudentAccount("sv_101");
        
        System.out.println("User: " + acc1.username + " | Role: " + acc1.getRole());
        System.out.println("User: " + acc2.username + " | Role: " + acc2.getRole());
     }

}

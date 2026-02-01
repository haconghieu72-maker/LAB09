/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class MainBai4 {
     public static void main(String[] args) {
        // Test Bài 4
        ShippingService s1 = new StandardShipping(10, 2); // 10km, 2kg
        System.out.println("Phi giao hang tieu chuan: " + s1.calculateFee() + " VNĐ");
     }
}

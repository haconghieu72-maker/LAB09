/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class MainBai8 {
    public static void main(String[] args) {
     double giaTriDonHang = 1000000;
    
    // Đa hình qua Interface
    ThanhToan kieuThanhToan;

    kieuThanhToan = new ThanhToanTienMat();
    System.out.println("Tien mat: " + kieuThanhToan.thanhToan(giaTriDonHang));

    kieuThanhToan = new ThanhToanThe();
    System.out.println("Dung the (phi 2%): " + kieuThanhToan.thanhToan(giaTriDonHang));
} 
}

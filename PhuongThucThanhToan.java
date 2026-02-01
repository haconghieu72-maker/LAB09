/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public abstract class PhuongThucThanhToan {
   protected String tenPhuongThuc;

    public abstract double phiGiaoDich(double soTien);

    public void hienThi() {
        System.out.println("Phuong thuc: " + tenPhuongThuc);
    }  
}

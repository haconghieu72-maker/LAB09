/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class ThanhToanThe extends PhuongThucThanhToan implements ThanhToan{

  public ThanhToanThe() { this.tenPhuongThuc = "The Ngan hang"; }

    @Override
    public double phiGiaoDich(double soTien) { return soTien * 0.02; }

    @Override
    public double thanhToan(double soTien) {
        return soTien + phiGiaoDich(soTien);
    }
}

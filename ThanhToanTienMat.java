/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class ThanhToanTienMat extends PhuongThucThanhToan implements ThanhToan {


    public ThanhToanTienMat() { this.tenPhuongThuc = "Tien mat"; }

    @Override
    public double phiGiaoDich(double soTien) { return 0; }

    @Override
    public double thanhToan(double soTien) {
        return soTien + phiGiaoDich(soTien);
    }
}


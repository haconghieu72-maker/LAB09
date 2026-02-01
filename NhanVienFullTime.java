/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
class NhanVienFullTime extends NhanVien {
      private final double luongCoBan;
    private final double thuong;

    public NhanVienFullTime(String maNV, String tenNV, double luongCoBan, double thuong) {
        super(maNV, tenNV);
        this.luongCoBan = luongCoBan;
        this.thuong = thuong;
    }

    @Override
    public double tinhLuong() {
        return luongCoBan + thuong;
    }
}
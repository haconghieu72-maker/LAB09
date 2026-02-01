/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
class NhanVienPartTime extends NhanVien {
     private final int soGioLam;
    private final double luongGio;

    public NhanVienPartTime(String maNV, String tenNV, int soGioLam, double luongGio) {
        super(maNV, tenNV);
        this.soGioLam = soGioLam;
        this.luongGio = luongGio;
    }

    @Override
    public double tinhLuong() {
        return soGioLam * luongGio;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public abstract class NhanVien {
    protected String maNV;
    protected String tenNV;

    public NhanVien(String maNV, String tenNV) {
        this.maNV = maNV;
        this.tenNV = tenNV;
    }

    // Phương thức trừu tượng: buộc các lớp con phải tự định nghĩa cách tính lương
    public abstract double tinhLuong();

    public void hienThi() {
        System.out.printf("Mã: %-10s | Tên: %-20s | Lương: %,.0f VNĐ%n", 
                maNV, tenNV, tinhLuong());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class MainBai7 {
    public static void main(String[] args) {
          // Tạo mảng NhanVien có thể chứa cả FullTime và PartTime
        NhanVien[] danhSachNV = new NhanVien[3];

        // Thêm dữ liệu (Upcasting - Đa hình)
        danhSachNV[0] = new NhanVienFullTime("FT01", "Nguyen Van A", 15000000, 2000000);
        danhSachNV[1] = new NhanVienPartTime("PT01", "Tran Thi B", 80, 50000);
        danhSachNV[2] = new NhanVienFullTime("FT02", "Le Van C", 12000000, 1000000);

        System.out.println("===== DANH SACH LUONG NHAN VIEN =====");
        
        // Duyệt mảng và gọi phương thức (Tính đa hình thể hiện ở đây)
        for (NhanVien nv : danhSachNV) {
            nv.hienThi(); 
        }
    }
}

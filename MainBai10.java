/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.util.ArrayList;
import java.util.List;
public class MainBai10 {
    public static void main(String[] args) {
        // Tạo danh sách DongVat
        List<DongVat> danhSach = new ArrayList<>();
        
        danhSach.add(new Cho("Lu", 3));
        danhSach.add(new Chim("Se", 1));
        danhSach.add(new Cho("Bec-gie", 5));
        danhSach.add(new Chim("Dai bang", 2));

        // Duyệt danh sách
        for (DongVat dv : danhSach) {
            dv.hienThi();
            dv.keu(); // Đa hình phương thức keu()

            // Kiểm tra nếu có thể bay
            if (dv instanceof CoTheBay coTheBay) {
                coTheBay.bay(); // Ép kiểu để gọi phương thức bay()
            }
            System.out.println("-------------------------");
        }
    }
}

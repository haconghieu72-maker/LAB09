/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject16;

/**
 *
 * @author Admin
 */
public class Mainbai2 {
       public static void main(String[] args) {
    System.out.println("\n=== BAI 2: Bao Cao ===");
        Report[] reportList = {
            new PDFReport("Doanh thu thang 10"),
            new ExcelReport("Danh sach nhan vien")
        };
        // Sử dụng vòng lặp để thấy rõ tính đa hình
        for (Report r : reportList) {
            r.generate(); // Tự động gọi đúng phương thức của lớp con
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject16;

/**
 *
 * @author Admin
 */
public class PDFReport extends Report {
   public PDFReport(String title) { super(title); }
    @Override
    public void generate() { System.out.println("Dang xuat file PDF: " + title); }
}

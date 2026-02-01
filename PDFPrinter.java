/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class PDFPrinter extends Printer {
    public PDFPrinter(String name) { super(name); }
    @Override
    public void print() {
        System.out.println("May in PDF [" + printerName + "]: Dang xuat du lieu ra file .pdf...");
    }
}

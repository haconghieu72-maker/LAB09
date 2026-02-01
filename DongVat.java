/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public abstract class DongVat {
    protected String ten;
    protected int tuoi;

    public DongVat(String ten, int tuoi) {
        this.ten = ten;
        this.tuoi = tuoi;
    }

    public abstract void keu(); // Phương thức trừu tượng

    public void hienThi() {
        System.out.print("Ten: " + ten + ", Tuoi: " + tuoi + " -> Tieng keu: ");
    }
}

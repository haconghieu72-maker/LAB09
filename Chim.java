/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class Chim  extends DongVat implements CoTheBay {
    public Chim(String ten, int tuoi) {
        super(ten, tuoi);
    }

    @Override
    public void keu() {
        System.out.println("Chip chip");
    }

    @Override
    public void bay() {
        System.out.println("Chim đang bay tren troi...");
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class LaserPrinter extends Printer {
     public LaserPrinter(String name) { super(name); }
    @Override
    public void print() {
        System.out.println("Máy in Laser [" + printerName + "]: Dang dung tia laser va bot muc de in...");
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public abstract class Printer {
   protected String printerName;

    public Printer(String printerName) {
        this.printerName = printerName;
    }

    public abstract void print();
} 


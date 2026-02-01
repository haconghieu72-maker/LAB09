/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class ErrorAlert extends SystemAlert  {
       public ErrorAlert(String msg) { super(msg); }
    @Override
    public void show() {
        System.out.println("!!! LOI HE THONG !!!");
        System.out.println("Canh bao: " + message);
        System.out.println("!!!!!!!!!!!!!!!!!!!!");
    }
}

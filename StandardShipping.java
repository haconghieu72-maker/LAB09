/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class StandardShipping extends ShippingService {
    public StandardShipping(double d, double w) { super(d, w); }
    @Override
    public double calculateFee() {
        return distance * 5000 + weight * 2000;
    }
}

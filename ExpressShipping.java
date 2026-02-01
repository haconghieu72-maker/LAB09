/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public class ExpressShipping extends ShippingService{
     public ExpressShipping(double d, double w) { super(d, w); }
    @Override
    public double calculateFee() {
        return (distance * 8000 + weight * 3000) * 1.2;
    }
}

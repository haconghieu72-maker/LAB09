/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author Duc
 */
public abstract class ShippingService {
      protected double distance;
    protected double weight;

    public ShippingService(double distance, double weight) {
        this.distance = distance;
        this.weight = weight;
    }

    public abstract double calculateFee();
}


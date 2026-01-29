/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject16;

/**
 *
 * @author Admin
 */
public abstract class Report {

    protected String title; // Tiêu đề báo cáo 
    

    public Report(String title) {
        this.title = title;
    }

    // Phương thức generate(): Hành vi sinh nội dung
    public abstract void generate();
}

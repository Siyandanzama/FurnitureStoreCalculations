/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.icalculations;

/**
 *
 * @author Siyanda
 */
public class Calculations {
    private double price;
    private int duration;
    
    public Calculations (double price, int duration){
        this.price = price;
        this.duration = duration;
      
      }
     
     public double GetVat(){
         return this.price * 0.15;
         
     }
    
     public double GetTotal(){
         return (this.price + GetVat()) * this.duration;
         
     }
}

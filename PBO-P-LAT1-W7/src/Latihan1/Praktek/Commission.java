/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan1.Praktek;

/**
 *
 * @author Salma
 */
public class Commission extends Hourly {
   private double totalSales;
   private double commissionRate;

   public Commission(String eName, String eAddress, String ePhone,
                     String socSecNumber, double rate, double commRate) {
      super(eName, eAddress, ePhone, socSecNumber, rate);
      commissionRate = commRate;
      totalSales = 0;
   }

   public void addSales(double sales) {
      totalSales += sales;
   }

   public double pay() {
      double payment = super.pay() + (commissionRate * totalSales);
      totalSales = 0;
      return payment;
   }
   
   public String toString() {
      String result = super.toString();
      result += "\nTotal Sales: " + totalSales;
      return result;
   }
}

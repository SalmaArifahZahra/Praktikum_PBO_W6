/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polymorphic.sorting;

/**
 *
 * @author Salma
 */
public class Salesperson implements Comparable {
    
    private String firstName, lastName;
    private int totalSales;


    public Salesperson(String first, String last, int sales) {
        firstName = first;
        lastName = last;
        totalSales = sales;
    }

    public String toString() {
        return lastName + ", " + firstName + ": " + totalSales;
    }

    public boolean equals(Object other) {
        return (lastName.equals(((Salesperson) other).getLastName())
                && firstName.equals(((Salesperson) other).getFirstName()));
    }

    // Membandingkan dua salesperson berdasarkan totalSales
    // Jika sama, bandingkan nama belakang secara alfabet terbalik (reverse
    // alphabetical)
     public int compareTo(Object other) {
        Salesperson obj = (Salesperson) other;
        if (this.totalSales != obj.totalSales)
            return this.totalSales - obj.totalSales; // bandingkan berdasarkan penjualan
        else
            return obj.lastName.compareTo(this.lastName); // jika sama, urut terbalik
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getSales() {
        return totalSales;
    }


}

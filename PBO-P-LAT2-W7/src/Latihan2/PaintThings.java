/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Latihan2;

import java.text.DecimalFormat;

/**
 *
 * @author Salma
 */
public class PaintThings {
    public static void main(String[] args) {
        final double COVERAGE = 350.0;
        Paint paint = new Paint(COVERAGE);

  
        Rectangle deck = new Rectangle(20, 35);
        Sphere bigBall = new Sphere(15);
        Cylinder tank = new Cylinder(10, 30);

        // Amount calculations
        double deckAmt = paint.amount(deck);
        double ballAmt = paint.amount(bigBall);
        double tankAmt = paint.amount(tank);

        // Print result
        System.out.println("\nAmount of paint needed:");
        System.out.printf("Deck: %.2f gallons\n", deckAmt);
        System.out.printf("Big Ball: %.2f gallons\n", ballAmt);
        System.out.printf("Tank: %.2f gallons\n", tankAmt);
    }
}

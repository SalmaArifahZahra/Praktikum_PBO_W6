/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polymorphic.sorting;

/**
 *
 * @author Salma
 */
import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("How many strings do you want to sort? ");
        int size = scan.nextInt();
        scan.nextLine();

        String[] strList = new String[size];
        System.out.println("Enter the strings:");
        for (int i = 0; i < size; i++)
            strList[i] = scan.nextLine();

        Sorting.insertionSort(strList);

        System.out.println("\nYour strings in sorted order:");
        for (String s : strList)
            System.out.println(s);
    }
}


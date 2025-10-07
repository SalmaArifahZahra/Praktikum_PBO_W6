/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan1.Praktek;

/**
 *
 * @author Salma
 */
// Staff.java
public class Staff {
    private StaffMember[] staffList;

    // Constructor
    public Staff() {
        staffList = new StaffMember[8]; // ubah jadi 8

        staffList[0] = new Executive("Sam", "123 Main Line",
                "555-0469", "123-45-6789", 2423.07);

        staffList[1] = new Employee("Carla", "456 Off Line",
                "555-0101", "987-65-4321", 1246.15);

        staffList[2] = new Employee("Woody", "789 Off Rocker",
                "555-0000", "010-20-3040", 1169.23);

        staffList[3] = new Hourly("Diane", "678 Fifth Ave.",
                "555-0690", "958-47-3625", 10.55);

        staffList[4] = new Volunter("Norm", "987 Suds Blvd.",
                "555-8374");

        staffList[5] = new Volunter("Cliff", "321 Duds Lane",
                "555-7282");

        // Tambahkan Commission employee 1
        Commission c1 = new Commission("Alice", "111 Apple St",
                "555-1234", "111-22-3333", 6.25, 0.20);
        c1.addHours(35);       // 35 jam
        c1.addSales(400);      // $400 sales
        staffList[6] = c1;

        // Tambahkan Commission employee 2
        Commission c2 = new Commission("Bob", "222 Banana Ave",
                "555-5678", "222-33-4444", 9.75, 0.15);
        c2.addHours(40);       // 40 jam
        c2.addSales(950);      // $950 sales
        staffList[7] = c2;
    }

    // Method pay day
    public void payday() {
        double amount;

        for (int count = 0; count < staffList.length; count++) {
            System.out.println(staffList[count]);

            amount = staffList[count].pay(); // polymorphism

            if (amount == 0.0)
                System.out.println("Thanks!");
            else
                System.out.println("Paid: " + amount);

            System.out.println("-----------------------------------");
        }
    }
}

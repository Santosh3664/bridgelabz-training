package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read ages and heights of Amar, Akbar, and Anthony
        System.out.print("Enter Amar's age and height: ");
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();

        // Determine the youngest friend by comparing ages
        String youngestFriend = "Amar";
        int minAge = amarAge;
        if (akbarAge < minAge) {
            minAge = akbarAge;
            youngestFriend = "Akbar";
        }
        if (anthonyAge < minAge) {
            minAge = anthonyAge;
            youngestFriend = "Anthony";
        }

        // Determine the tallest friend by comparing heights
        String tallestFriend = "Amar";
        double maxHeight = amarHeight;
        if (akbarHeight > maxHeight) {
            maxHeight = akbarHeight;
            tallestFriend = "Akbar";
        }
        if (anthonyHeight > maxHeight) {
            maxHeight = anthonyHeight;
            tallestFriend = "Anthony";
        }

        // Display the youngest and tallest friends
        System.out.println("Youngest friend is " + youngestFriend + " (age " + minAge + ")");
        System.out.println("Tallest friend is " + tallestFriend + " (height " + maxHeight + ")");

        // Close the Scanner stream
        input.close();
    }
}

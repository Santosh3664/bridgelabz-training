package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class PowerFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent from user
        System.out.print("Enter base number: ");
        int number = input.nextInt();
        System.out.print("Enter power: ");
        int power = input.nextInt();

        // Validate positive integers
        if (number > 0 && power >= 0) {
            // Initialize result variable and multiply number power times
            long result = 1L;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }

            // Display the computed power
            System.out.println(number + " raised to power " + power + " is " + result);
        } else {
            System.out.println("Please enter positive integers");
        }

        // Close the Scanner stream
        input.close();
    }
}

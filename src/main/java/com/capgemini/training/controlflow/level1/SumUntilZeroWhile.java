package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class SumUntilZeroWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Initialize total and read the first number from user
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double number = input.nextDouble();

        // Accumulate entered numbers until the user enters 0
        while (number != 0.0) {
            total += number;
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextDouble();
        }

        // Display the final total
        System.out.println("Total sum is " + total);

        // Close the Scanner stream
        input.close();
    }
}

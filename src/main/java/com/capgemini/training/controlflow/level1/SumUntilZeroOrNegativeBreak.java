package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class SumUntilZeroOrNegativeBreak {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Initialize total variable
        double total = 0.0;

        // Loop infinitely until user enters 0 or a negative number
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double number = input.nextDouble();

            // Break the loop if input is zero or negative
            if (number <= 0.0) {
                break;
            }

            // Add valid positive input to total
            total += number;
        }

        // Display the final total
        System.out.println("Total sum is " + total);

        // Close the Scanner stream
        input.close();
    }
}

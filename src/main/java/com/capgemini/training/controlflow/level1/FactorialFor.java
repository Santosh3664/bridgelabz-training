package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read natural number from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check if input is a natural number
        if (number > 0) {
            // Initialize factorial result
            long factorial = 1L;

            // Multiply numbers from 1 up to number using for loop
            for (int counter = 1; counter <= number; counter++) {
                factorial *= counter;
            }

            // Print the computed factorial
            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the Scanner stream
        input.close();
    }
}

package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read positive integer from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check if input is a positive integer
        if (number > 0) {
            // Initialize factorial result and counter
            long factorial = 1L;
            int counter = 1;

            // Multiply numbers from 1 up to number using while loop
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            // Print the computed factorial
            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner stream
        input.close();
    }
}

package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class FactorsFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read positive integer from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate positive integer
        if (number > 0) {
            // Find and print all factors less than number using for loop
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner stream
        input.close();
    }
}

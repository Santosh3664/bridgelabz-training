package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class NaturalNumberSumFormula {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check if the number is a natural number (positive integer)
        if (number > 0) {
            // Compute sum of n natural numbers using formula
            int sumOfNaturalNumbers = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sumOfNaturalNumbers);
        } else {
            // Print message when input is not a natural number
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the Scanner stream
        input.close();
    }
}

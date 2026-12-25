package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class OddEvenRange {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read upper bound from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check if input is a natural number
        if (number > 0) {
            // Iterate from 1 to number and print whether each is odd or even
            for (int current = 1; current <= number; current++) {
                if (current % 2 == 0) {
                    System.out.println(current + " is even number");
                } else {
                    System.out.println(current + " is odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the Scanner stream
        input.close();
    }
}

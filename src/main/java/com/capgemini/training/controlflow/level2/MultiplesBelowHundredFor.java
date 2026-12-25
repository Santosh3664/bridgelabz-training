package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class MultiplesBelowHundredFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define upper limit and read positive integer less than 100
        int upperLimit = 100;
        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        // Validate number is positive and less than 100
        if (number > 0 && number < upperLimit) {
            // Loop backward from 100 down to 1 to find multiples below 100
            for (int i = upperLimit; i >= 1; i--) {
                if (i == upperLimit || i % number != 0) {
                    continue;
                }
                System.out.println(i);
            }
        } else {
            System.out.println("Please enter a positive integer less than 100");
        }

        // Close the Scanner stream
        input.close();
    }
}

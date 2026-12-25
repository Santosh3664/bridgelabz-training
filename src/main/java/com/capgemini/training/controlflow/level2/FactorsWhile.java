package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class FactorsWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read positive integer from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Validate positive integer
        if (number > 0) {
            // Initialize counter and find all factors less than number using while loop
            int counter = 1;
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner stream
        input.close();
    }
}

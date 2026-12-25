package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define upper limit and read positive integer less than 100
        int upperLimit = 100;
        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        // Validate number is positive and less than 100
        if (number > 0 && number < upperLimit) {
            // Initialize counter below 100 and iterate downward using while loop
            int counter = upperLimit - 1;
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("Please enter a positive integer less than 100");
        }

        // Close the Scanner stream
        input.close();
    }
}

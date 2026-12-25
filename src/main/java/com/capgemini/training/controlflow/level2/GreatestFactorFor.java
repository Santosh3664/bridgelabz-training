package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer from user and initialize greatestFactor
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int greatestFactor = 1;

        // Loop backward from number - 1 down to 1 to find the greatest proper factor
        for (int i = number - 1; i >= 1; i--) {
            if (number % i == 0) {
                greatestFactor = i;
                break;
            }
        }

        // Display the greatest factor beside the number itself
        System.out.println("Greatest factor of " + number + " beside itself is " + greatestFactor);

        // Close the Scanner stream
        input.close();
    }
}

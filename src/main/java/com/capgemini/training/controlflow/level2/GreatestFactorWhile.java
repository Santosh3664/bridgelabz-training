package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class GreatestFactorWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer from user and initialize greatestFactor and counter
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int greatestFactor = 1;
        int counter = number - 1;

        // Loop backward using while loop until the greatest factor is found
        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break;
            }
            counter--;
        }

        // Display the greatest factor beside the number itself
        System.out.println("Greatest factor of " + number + " beside itself is " + greatestFactor);

        // Close the Scanner stream
        input.close();
    }
}

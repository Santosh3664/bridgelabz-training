package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent from user
        System.out.print("Enter base number: ");
        int number = input.nextInt();
        System.out.print("Enter power: ");
        int power = input.nextInt();

        // Initialize result and counter variables
        long result = 1L;
        int counter = 0;

        // Multiply result by number until counter reaches power
        while (counter < power) {
            result *= number;
            counter++;
        }

        // Display the computed power
        System.out.println(number + " raised to power " + power + " is " + result);

        // Close the Scanner stream
        input.close();
    }
}

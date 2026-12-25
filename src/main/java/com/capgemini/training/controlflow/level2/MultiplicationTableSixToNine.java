package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define table range constants and read target number
        int startMultiplier = 6;
        int endMultiplier = 9;
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Print multiplication table from 6 to 9 using for loop
        for (int multiplier = startMultiplier; multiplier <= endMultiplier; multiplier++) {
            int product = number * multiplier;
            System.out.println(number + " * " + multiplier + " = " + product);
        }

        // Close the Scanner stream
        input.close();
    }
}

package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class NaturalNumberSumCompareWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input from the user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Verify the input is a natural number
        if (number > 0) {
            // Compute sum using mathematical formula
            int formulaSum = number * (number + 1) / 2;

            // Compute sum using while loop
            int loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            // Compare both results and display output
            boolean isMatching = (formulaSum == loopSum);
            System.out.println("Formula sum: " + formulaSum);
            System.out.println("While loop sum: " + loopSum);
            System.out.println("Both computations match: " + isMatching);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the Scanner stream
        input.close();
    }
}

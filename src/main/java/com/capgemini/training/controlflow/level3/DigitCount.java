package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class DigitCount {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input and initialize count variable
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        int count = 0;

        // Handle zero explicitly since it has 1 digit
        if (number == 0) {
            count = 1;
        } else {
            // Remove the last digit in each iteration until number becomes 0
            while (number != 0) {
                number = number / 10;
                count++;
            }
        }

        // Display total number of digits
        System.out.println("Number of digits is " + count);

        // Close the Scanner stream
        input.close();
    }
}

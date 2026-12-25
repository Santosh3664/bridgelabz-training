package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class HarshadNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input and initialize digit sum and temporary working variable
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int tempNumber = number;
        int sumOfDigits = 0;

        // Calculate sum of digits using while loop
        while (tempNumber != 0) {
            int digit = tempNumber % 10;
            sumOfDigits += digit;
            tempNumber = tempNumber / 10;
        }

        // Check if number is divisible by the sum of its digits
        if (sumOfDigits != 0 && number % sumOfDigits == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }

        // Close the Scanner stream
        input.close();
    }
}

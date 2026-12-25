package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class PrimeNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize isPrime flag
        boolean isPrime = true;

        // Numbers less than or equal to 1 are not prime
        if (number <= 1) {
            isPrime = false;
        } else {
            // Check divisibility from 2 up to number - 1
            for (int divisor = 2; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Display whether the number is prime
        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }

        // Close the Scanner stream
        input.close();
    }
}

package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class AbundantNumberCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input and initialize sum of proper divisors
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int divisorSum = 0;

        // Sum all divisors strictly less than number using for loop
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                divisorSum += i;
            }
        }

        // Check whether sum of divisors exceeds the number
        if (divisorSum > number) {
            System.out.println("Abundant Number");
        } else {
            System.out.println("Not an Abundant Number");
        }

        // Close the Scanner stream
        input.close();
    }
}

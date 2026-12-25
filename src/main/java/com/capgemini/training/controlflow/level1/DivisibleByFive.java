package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define divisor constant and read number from user
        int divisor = 5;
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility by 5 using modulus operator
        boolean isDivisible = (number % divisor == 0);

        // Display the result
        System.out.println("Is the number " + number + " divisible by " + divisor + "? " + isDivisible);

        // Close the Scanner stream
        input.close();
    }
}

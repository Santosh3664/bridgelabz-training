package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class NumberSignCheck {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read integer input from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is positive, negative, or zero
        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

        // Close the Scanner stream
        input.close();
    }
}

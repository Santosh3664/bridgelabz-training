package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class FirstIsSmallest {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read three numbers from the user
        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check if the first number is smaller than both second and third
        boolean isFirstSmallest = (number1 < number2) && (number1 < number3);

        // Display the result
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        // Close the Scanner stream
        input.close();
    }
}

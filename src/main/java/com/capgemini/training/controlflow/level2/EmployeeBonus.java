package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define bonus threshold and percentage constants
        int requiredServiceYears = 5;
        double bonusRate = 0.05;

        // Read employee salary and years of service
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Calculate bonus if years of service exceeds 5 years
        double bonusAmount = 0.0;
        if (yearsOfService > requiredServiceYears) {
            bonusAmount = salary * bonusRate;
        }

        // Print the calculated bonus amount
        System.out.println("Bonus amount is " + bonusAmount);

        // Close the Scanner stream
        input.close();
    }
}

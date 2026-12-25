package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class LeapYearLogical {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define Gregorian start year and read input year
        int gregorianStartYear = 1582;
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Check leap year using a single if condition with logical && and || operators
        if (year >= gregorianStartYear && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        // Close the Scanner stream
        input.close();
    }
}

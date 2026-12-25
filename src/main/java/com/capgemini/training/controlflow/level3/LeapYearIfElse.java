package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class LeapYearIfElse {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define Gregorian start year and read input year
        int gregorianStartYear = 1582;
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Check Gregorian calendar boundary and leap year conditions using if-else
        if (year < gregorianStartYear) {
            System.out.println("Year must be >= " + gregorianStartYear + " for Gregorian calendar.");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        // Close the Scanner stream
        input.close();
    }
}

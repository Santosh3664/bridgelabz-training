package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class BmiCalculator {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read weight in kg and height in cm
        double cmPerMeter = 100.0;
        System.out.print("Enter weight in kg: ");
        double weightKg = input.nextDouble();
        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        // Convert height to meters and compute BMI
        double heightMeters = heightCm / cmPerMeter;
        double bmi = weightKg / (heightMeters * heightMeters);

        // Determine weight status based on BMI table
        String weightStatus;
        if (bmi < 18.5) {
            weightStatus = "Underweight";
        } else if (bmi < 25.0) {
            weightStatus = "Normal";
        } else if (bmi < 40.0) {
            weightStatus = "Overweight";
        } else {
            weightStatus = "Obese";
        }

        // Display BMI and weight status
        System.out.println("BMI is " + bmi + " (" + weightStatus + ")");

        // Close the Scanner stream
        input.close();
    }
}

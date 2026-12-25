package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read marks for Physics, Chemistry, and Maths
        System.out.print("Enter Physics marks: ");
        double physicsMarks = input.nextDouble();
        System.out.print("Enter Chemistry marks: ");
        double chemistryMarks = input.nextDouble();
        System.out.print("Enter Maths marks: ");
        double mathsMarks = input.nextDouble();

        // Calculate average mark (percentage across 3 subjects out of 100)
        int subjectCount = 3;
        double averageMark = (physicsMarks + chemistryMarks + mathsMarks) / subjectCount;

        // Determine grade and remarks based on percentage criteria
        String grade;
        String remarks;
        if (averageMark >= 80.0) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (averageMark >= 70.0) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (averageMark >= 60.0) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (averageMark >= 50.0) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (averageMark >= 40.0) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        // Display average mark, grade, and remarks
        System.out.println("Average Mark: " + averageMark + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        // Close the Scanner stream
        input.close();
    }
}

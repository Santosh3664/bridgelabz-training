package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Define minimum voting age and read person's age
        int minimumVotingAge = 18;
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Check if the person is eligible to vote
        if (age >= minimumVotingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        // Close the Scanner stream
        input.close();
    }
}

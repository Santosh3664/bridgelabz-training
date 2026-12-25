package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class RocketLaunchFor {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read starting countdown value from the user
        System.out.print("Enter countdown start value: ");
        int startCount = input.nextInt();

        // Count down from startCount to 1 using a for loop
        for (int counter = startCount; counter >= 1; counter--) {
            System.out.println(counter);
        }

        // Close the Scanner stream
        input.close();
    }
}

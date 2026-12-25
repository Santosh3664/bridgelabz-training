package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class RocketLaunchWhile {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read starting countdown value from the user
        System.out.print("Enter countdown start value: ");
        int counter = input.nextInt();

        // Count down to 1 using a while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Close the Scanner stream
        input.close();
    }
}

package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sidesCount = 4;
        System.out.print("Enter perimeter: ");
        double perimeter = input.nextDouble();
        double side = perimeter / sidesCount;
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}

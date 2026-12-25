package com.capgemini.training.controlflow.level3;

public class DayOfWeek {
    public static void main(String[] args) {
        // Read month, day, and year from command-line arguments
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Compute Gregorian calendar intermediate values using integer division
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;

        // Print day of the week (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
        System.out.println(d0);
    }
}

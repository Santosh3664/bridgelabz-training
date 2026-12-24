package com.capgemini.training.programmingelement;

public class SamAverageMark {
    public static void main(String[] args) {
        int mathsMark = 94;
        int physicsMark = 95;
        int chemistryMark = 96;
        int totalSubjects = 3;
        double averagePercent = (double) (mathsMark + physicsMark + chemistryMark) / totalSubjects;
        System.out.println("Sam's average mark in PCM is " + averagePercent);
    }
}

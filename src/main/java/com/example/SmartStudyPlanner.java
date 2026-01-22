package com.example;

import java.util.Scanner;

public class SmartStudyPlanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] subjects = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter subject " + (i + 1) + " name: ");
            subjects[i] = sc.nextLine();
        }

        System.out.print("Enter total study hours per day: ");
        int totalHours = sc.nextInt();

        // Use double for floating point division
        double hoursPerSubject = (double) totalHours / n;

        System.out.println("\n--- Daily Study Plan ---");
        for (String subject : subjects) {
            // Format to 2 decimal places
            System.out.printf("%s : %.2f hours%n", subject, hoursPerSubject);
        }

        sc.close();
    }
}

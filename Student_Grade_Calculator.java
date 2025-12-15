package Task2;

import java.util.Scanner;

public class Student_Grade_Calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int subjects = 6;
        int total = 0;

        System.out.println("Enter your Marks : ");

        for (int i = 1; i <= subjects; i++) {
            System.out.print("Subject" + i + " (out of 100): ");
            int marks = sc.nextInt();

            // Validation (0 to 100)
            while (marks < 0 || marks > 100) {
                System.out.print("Invalid! Enter marks between 0 and 100: ");
                marks = sc.nextInt();
            }

            total += marks;
        }

        double average = (double) total / subjects;

        char grade;
        if (average >= 90) grade = 'A';
        else if (average >= 80) grade = 'B';
        else if (average >= 70) grade = 'C';
        else if (average >= 60) grade = 'D';
        else grade = 'F';

        System.out.println("\n----- RESULT -----");
        System.out.println("Total Marks: " + total + " / 600");
        System.out.printf("Average Percentage:", average);
        System.out.println("Grade: " + grade);

        // ✔ NEW MESSAGE CONDITION
        if (average < 40) {
            System.out.println("Keep practicing — improvement will come! 💪");
        } else {
            System.out.println("Congratulations 🎉🎉");
        }
    }
}

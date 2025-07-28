package wiprojavaassign;

import java.util.Scanner;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input marks
        System.out.print("Enter your marks (0 - 100): ");
        int marks = sc.nextInt();

        // Validate and assign grade
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks entered!");
        } else if (marks < 25) {
            System.out.println("Grade: F");
        } else if (marks < 45) {
            System.out.println("Grade: E");
        } else if (marks < 50) {
            System.out.println("Grade: D");
        } else if (marks < 60) {
            System.out.println("Grade: C");
        } else if (marks < 80) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: A");
        }
}
}
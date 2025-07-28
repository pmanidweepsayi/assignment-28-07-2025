package wiprojavaassign;

import java.util.Scanner;

public class Attendence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter number of classes held: ");
        int totalClasses = sc.nextInt();

        System.out.print("Enter number of classes attended: ");
        int attendedClasses = sc.nextInt();

        // Calculate attendance percentage
        double percentage = ((double) attendedClasses / totalClasses) * 100;

        // Display percentage
        System.out.printf("Attendance Percentage: %.2f%%\n", percentage);

        // Check eligibility
        if (percentage >= 70) {
            System.out.println("Student is allowed to sit in the exam.");
        } else {
            System.out.println("Student is NOT allowed to sit in the exam.");
        }

        sc.close();
    }
}

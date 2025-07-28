package wiprojavaassign;

import java.util.Scanner;

public class Medicalattendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input total classes and attended classes
        System.out.print("Enter number of classes held: ");
        int totalClasses = sc.nextInt();

        System.out.print("Enter number of classes attended: ");
        int attendedClasses = sc.nextInt();

        // Calculate attendance percentage
        double percentage = ((double) attendedClasses / totalClasses) * 100;
        System.out.printf("Attendance Percentage: %.2f%%\n", percentage);

        // Check if attendance is sufficient
        if (percentage >= 70) {
            System.out.println("Student is allowed to sit in the exam.");
        } else {
            // Ask about medical cause
            System.out.print("Do you have a medical cause? (Y/N): ");
            char medicalCause = sc.next().charAt(0);

            // Decision based on medical cause
            if (medicalCause == 'Y' || medicalCause == 'y') {
                System.out.println("Student is allowed to sit in the exam due to medical cause.");
            } else {
                System.out.println("Student is NOT allowed to sit in the exam.");
            }
        }

        sc.close();
    }
}

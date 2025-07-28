package wiprojavaassign;

import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take user input
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your roll number: ");
        String rollNumber = sc.nextLine();

        System.out.print("Enter your field of interest: ");
        String interest = sc.nextLine();

        // Output the message
        System.out.println("Hey, my name is " + name + " and my roll number is " + rollNumber +
                           ". My field of interest is " + interest + ".");

        sc.close();
    }
}

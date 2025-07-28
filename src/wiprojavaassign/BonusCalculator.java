package wiprojavaassign;

import java.util.Scanner;

public class BonusCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input salary and years of service
        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter your years of service: ");
        int years = sc.nextInt();

       
        if (years > 6) 
        {
        	
            double bonus = salary * 0.10;
            double finalSalary = salary + bonus;
            System.out.println("You are eligible for a bonus of: ₹" + finalSalary);
        } 
        else 
        {
            System.out.println("You are not eligible for a bonus.");
        }

        sc.close();
    }
}

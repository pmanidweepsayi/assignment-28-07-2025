package wiprojavaassign;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class StudentValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Register Number: ");
            String regNo = sc.nextLine();

            System.out.print("Enter Mobile Number: ");
            String mobileNo = sc.nextLine();

            // Check length conditions
            if (regNo.length() != 9 || mobileNo.length() != 10) {
                throw new IllegalArgumentException("Register number must be 9 chars and mobile number must be 10 digits.");
            }

            // Check if Register Number contains only alphabets and digits
            if (!regNo.matches("[a-zA-Z0-9]+")) {
                throw new NoSuchElementException("Register number contains invalid characters.");
            }

            // Check if Mobile Number contains only digits
            if (!mobileNo.matches("\\d+")) {
                throw new NumberFormatException("Mobile number must contain only digits.");
            }

            System.out.println("valid");

        } catch (IllegalArgumentException | NumberFormatException | NoSuchElementException e) {
            System.out.println("invalid");
        }

        sc.close();
    }
}

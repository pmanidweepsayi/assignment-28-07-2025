import java.util.Scanner;

public class Calculator {

    // Method for addition
    public void add(int a, int b) {
        int result = a + b;
        System.out.println("Addition: " + result);
    }

    // Method for subtraction
    public void diff(int a, int b) {
        int result = a - b;
        System.out.println("Difference: " + result);
    }

    // Method for multiplication
    public void mul(int a, int b) {
        int result = a * b;
        System.out.println("Multiplication: " + result);
    }

    // Method for division
    public void div(int a, int b) {
        if (b != 0) {
            double result = (double) a / b;
            System.out.println("Division: " + result);
        } else {
            System.out.println("Division by zero is not allowed.");
        }
    }

    // Main method to take input and call methods
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        // Taking input from user
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        // Invoking methods
        calc.add(num1, num2);
        calc.diff(num1, num2);
        calc.mul(num1, num2);
        calc.div(num1, num2);
    }
}

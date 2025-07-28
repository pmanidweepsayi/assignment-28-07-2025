package wiprojavaassign;

public class Calculator {

    // Method for addition
    public void add(double a, double b) {
        double result = a + b;
        System.out.println("Addition: " + result);
    }

    // Method for subtraction
    public void diff(double a, double b) {
        double result = a - b;
        System.out.println("Difference: " + result);
    }

    // Method for multiplication
    public void mul(double a, double b) {
        double result = a * b;
        System.out.println("Multiplication: " + result);
    }

    // Method for division
    public void div(double a, double b) {
        if (b != 0) {
            double result = a / b;
            System.out.println("Division: " + result);
        } else {
            System.out.println("Cannot divide by zero!");
        }
    }

    // Main method to test the Calculator
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        double num1 = 25;
        double num2 = 5;

        calc.add(num1, num2);
        calc.diff(num1, num2);
        calc.mul(num1, num2);
        calc.div(num1, num2);
    }
}

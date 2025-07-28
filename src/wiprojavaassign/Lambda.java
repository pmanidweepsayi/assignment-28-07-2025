package wiprojavaassign;

import java.util.Scanner;

interface PerformOperation {
    boolean check(int a);
}

public class Lambda {

    // Check if number is odd
    public static PerformOperation isOdd() {
        return a -> a % 2 != 0;
    }

    // Check if number is prime
    public static PerformOperation isPrime() {
        return a -> {
            if (a < 2) return false;
            for (int i = 2; i <= Math.sqrt(a); i++) {
                if (a % i == 0) return false;
            }
            return true;
        };
    }

    // Check if number is palindrome
    public static PerformOperation isPalindrome() {
        return a -> {
            int original = a;
            int reverse = 0;
            while (a != 0) {
                int digit = a % 10;
                reverse = reverse * 10 + digit;
                a /= 10;
            }
            return original == reverse;
        };
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        PerformOperation odd = isOdd();
        PerformOperation prime = isPrime();
        PerformOperation palindrome = isPalindrome();

        System.out.println("Is " + num + " odd? " + odd.check(num));
        System.out.println("Is " + num + " prime? " + prime.check(num));
        System.out.println("Is " + num + " palindrome? " + palindrome.check(num));

        sc.close();
    }
}

package wiprojavaassign;

import java.util.Scanner;

public class BikerRace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] speed = new int[5];
        int sum = 0;

        // Input the speed of 5 racers
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter speed of racer " + (i + 1) + ": ");
            speed[i] = sc.nextInt();
            sum += speed[i];
        }

        double average = sum / 5.0;
        System.out.println("\nAverage speed: " + average);

        // Display racers who qualify
        System.out.println("Qualifying racers (speed > average):");
        for (int i = 0; i < 5; i++) {
            if (speed[i] > average) {
                System.out.println("Racer " + (i + 1) + " with speed " + speed[i]);
            }
        }

        sc.close();
    }
}

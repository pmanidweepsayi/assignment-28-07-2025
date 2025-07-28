package wiprojavaassign;

import java.util.Scanner;

class Worker {
    protected String name;
    protected double salaryRate;

    public Worker(String name, double rate) {
        this.name = name;
        this.salaryRate = rate;
    }

    public double pay(int hours) {
        return 0.0; // To be overridden
    }
}

class DailyWorker extends Worker {
    public DailyWorker(String name, double rate) {
        super(name, rate);
    }

    @Override
    public double pay(int hours) {
        return hours * salaryRate;
    }
}

class SalariedWorker extends Worker {
    public SalariedWorker(String name, double rate) {
        super(name, rate);
    }

    @Override
    public double pay(int hours) {
        return 40 * salaryRate; // Always 40 hours pay
    }
}

public class WorkerTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Daily Worker Input
        System.out.print("Enter Daily Worker's name: ");
        String dName = sc.nextLine();
        System.out.print("Enter Daily Worker's hourly rate: ");
        double dRate = sc.nextDouble();
        System.out.print("Enter hours worked: ");
        int dHours = sc.nextInt();

        DailyWorker daily = new DailyWorker(dName, dRate);
        System.out.println("Pay for " + dName + ": ₹" + daily.pay(dHours));

        sc.nextLine(); // Clear newline

        // Salaried Worker Input
        System.out.print("\nEnter Salaried Worker's name: ");
        String sName = sc.nextLine();
        System.out.print("Enter Salaried Worker's hourly rate: ");
        double sRate = sc.nextDouble();
        System.out.print("Enter hours worked: ");
        int sHours = sc.nextInt();

        SalariedWorker salaried = new SalariedWorker(sName, sRate);
        System.out.println("Pay for " + sName + ": ₹" + salaried.pay(sHours));

        sc.close();
    }
}

package methods.Level1;
import java.util.Scanner;

public class SimpleInterest {

    static double calculateInterest(double principal,
                                    double rate, double time) {
        return (principal * rate * time) / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double principal = sc.nextDouble();

        System.out.print("Enter rate: ");
        double rate = sc.nextDouble();

        System.out.print("Enter time: ");
        double time = sc.nextDouble();

        double interest = calculateInterest(principal, rate, time);

        System.out.println("Simple Interest: " + interest);
        System.out.println("Principal: " + principal);
        System.out.println("Rate: " + rate);
        System.out.println("Time: " + time);

        sc.close();
    }
}
package methods.Level1;
import java.util.Scanner;

public class NaturalNumberSum {

    static long calculateSum(int number) {
        long sum = 0;

        for (int i = 1; i <= number; i++) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();

        if (number < 1) {
            System.out.println("Enter a positive number");
        } else {
            System.out.println("Sum: " + calculateSum(number));
        }

        sc.close();
    }
}
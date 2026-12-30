package arrays.Level1;
import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] numbers = new double[10];
        int count = 0;
        double sum = 0;

        while (count < numbers.length) {
            System.out.print("Enter positive number: ");
            double value = sc.nextDouble();

            if (value <= 0) {
                break;
            }

            numbers[count] = value;
            count++;
        }

        for (int i = 0; i < count; i++) {
            sum += numbers[i];
        }

        System.out.println("Array elements:");
        for (int i = 0; i < count; i++) {
            System.out.println(numbers[i]);
        }

        System.out.println("Sum = " + sum);
        sc.close();
    }
}
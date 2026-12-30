package methods.Level3;
import java.util.Scanner;

public class NumberFactorProperties {

    static int[] findFactors(int number) {
        int count = 0;

        for (int i = 1; i <= number; i++)
            if (number % i == 0)
                count++;

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= number; i++)
            if (number % i == 0)
                factors[index++] = i;

        return factors;
    }

    static int findGreatestFactor(int[] factors) {
        return factors[factors.length - 1];
    }

    static int sumProperFactors(int[] factors) {
        int sum = 0;

        for (int factor : factors)
            if (factor != factors[factors.length - 1])
                sum += factor;

        return sum;
    }

    static long productFactors(int[] factors) {
        long product = 1;

        for (int factor : factors)
            product *= factor;

        return product;
    }

    static double productCubeFactors(int[] factors) {
        double product = 1;

        for (int factor : factors)
            product *= Math.pow(factor, 3);

        return product;
    }

    static int factorial(int digit) {
        int result = 1;

        for (int i = 1; i <= digit; i++)
            result *= i;

        return result;
    }

    static boolean isStrong(int number) {
        int temp = number;
        int sum = 0;

        do {
            sum += factorial(temp % 10);
            temp /= 10;
        } while (temp > 0);

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter positive number: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        int[] factors = findFactors(number);
        int properSum = sumProperFactors(factors);

        System.out.print("Factors: ");
        for (int factor : factors)
            System.out.print(factor + " ");

        System.out.println("\nGreatest factor: "
                + findGreatestFactor(factors));
        System.out.println("Sum of proper factors: " + properSum);
        System.out.println("Product of factors: "
                + productFactors(factors));
        System.out.println("Product of cubes: "
                + productCubeFactors(factors));
        System.out.println("Perfect: " + (properSum == number));
        System.out.println("Abundant: " + (properSum > number));
        System.out.println("Deficient: " + (properSum < number));
        System.out.println("Strong: " + isStrong(number));

        sc.close();
    }
}
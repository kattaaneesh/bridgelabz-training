package methods.Level3;
import java.util.Scanner;

public class NumberTypeChecker {

    static boolean isPrime(int number) {
        if (number <= 1)
            return false;

        for (int i = 2; i <= number / i; i++) {
            if (number % i == 0)
                return false;
        }

        return true;
    }

    static int sumDigits(int number) {
        int sum = 0;

        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }

        return sum;
    }

    static boolean isNeon(int number) {
        return sumDigits(number * number) == number;
    }

    static boolean isSpy(int number) {
        int sum = 0;
        int product = 1;

        do {
            int digit = number % 10;
            sum += digit;
            product *= digit;
            number /= 10;
        } while (number > 0);

        return sum == product;
    }

    static boolean isAutomorphic(int number) {
        long square = (long) number * number;
        long divisor = 1;

        int temp = number;

        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }

        return square % divisor == number;
    }

    static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Enter a non-negative number");
            sc.close();
            return;
        }

        System.out.println("Prime: " + isPrime(number));
        System.out.println("Neon: " + isNeon(number));
        System.out.println("Spy: " + isSpy(number));
        System.out.println("Automorphic: " + isAutomorphic(number));
        System.out.println("Buzz: " + isBuzz(number));

        sc.close();
    }
}
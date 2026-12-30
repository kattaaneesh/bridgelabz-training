package methods.Level3;
import java.util.Scanner;

public class NumberCheckerProperties {

    static int countDigits(int number) {
        int count = 0;
        number = Math.abs(number);

        if (number == 0)
            return 1;

        while (number > 0) {
            count++;
            number /= 10;
        }

        return count;
    }

    static int[] getDigits(int number) {
        number = Math.abs(number);
        int count = countDigits(number);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        return digits;
    }

    static boolean isDuck(int[] digits) {
        for (int digit : digits) {
            if (digit != 0)
                return true;
        }
        return false;
    }

    static boolean isArmstrong(int number, int[] digits) {
        int sum = 0;

        for (int digit : digits)
            sum += (int) Math.pow(digit, digits.length);

        return sum == number;
    }

    static int[] findLargestTwo(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int digit : digits) {
            if (digit > largest) {
                second = largest;
                largest = digit;
            } else if (digit > second && digit != largest) {
                second = digit;
            }
        }

        return new int[]{largest, second};
    }

    static int[] findSmallestTwo(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int digit : digits) {
            if (digit < smallest) {
                second = smallest;
                smallest = digit;
            } else if (digit < second && digit != smallest) {
                second = digit;
            }
        }

        return new int[]{smallest, second};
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

        int[] digits = getDigits(number);

        System.out.println("Digit count: " + digits.length);
        System.out.println("Duck number: " + isDuck(digits));
        System.out.println("Armstrong number: "
                + isArmstrong(number, digits));

        int[] largest = findLargestTwo(digits);
        int[] smallest = findSmallestTwo(digits);

        System.out.println("Largest digit: " + largest[0]);
        System.out.println("Second largest distinct digit: "
                + largest[1]);

        System.out.println("Smallest digit: " + smallest[0]);
        System.out.println("Second smallest distinct digit: "
                + smallest[1]);

        sc.close();
    }
}
package methods.Level3;
import java.util.Scanner;

public class NumberDigitAnalysis {

    static int[] getDigits(int number) {
        String text = String.valueOf(number);
        int[] digits = new int[text.length()];

        for (int i = 0; i < digits.length; i++)
            digits[i] = text.charAt(i) - '0';

        return digits;
    }

    static int sumDigits(int[] digits) {
        int sum = 0;

        for (int digit : digits)
            sum += digit;

        return sum;
    }

    static int sumSquareDigits(int[] digits) {
        int sum = 0;

        for (int digit : digits)
            sum += (int) Math.pow(digit, 2);

        return sum;
    }

    static boolean isHarshad(int number, int[] digits) {
        int sum = sumDigits(digits);
        return sum != 0 && number % sum == 0;
    }

    static int[][] findFrequency(int[] digits) {
        int[] frequency = new int[10];

        for (int digit : digits)
            frequency[digit]++;

        int count = 0;

        for (int value : frequency)
            if (value > 0)
                count++;

        int[][] result = new int[count][2];
        int index = 0;

        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                result[index][0] = i;
                result[index][1] = frequency[i];
                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter positive number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        int[] digits = getDigits(number);

        System.out.println("Sum of digits: " + sumDigits(digits));
        System.out.println("Sum of squares: "
                + sumSquareDigits(digits));
        System.out.println("Harshad number: "
                + isHarshad(number, digits));

        int[][] frequency = findFrequency(digits);

        System.out.println("Digit\tFrequency");

        for (int[] row : frequency)
            System.out.println(row[0] + "\t" + row[1]);

        sc.close();
    }
}
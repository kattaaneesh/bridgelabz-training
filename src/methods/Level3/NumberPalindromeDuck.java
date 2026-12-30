package methods.Level3;
import java.util.Scanner;

public class NumberPalindromeDuck {

    static int[] getDigits(int number) {
        String text = String.valueOf(number);
        int[] digits = new int[text.length()];

        for (int i = 0; i < digits.length; i++)
            digits[i] = text.charAt(i) - '0';

        return digits;
    }

    static int[] reverseDigits(int[] digits) {
        int[] reverse = new int[digits.length];

        for (int i = 0; i < digits.length; i++)
            reverse[i] = digits[digits.length - 1 - i];

        return reverse;
    }

    static boolean compareArrays(int[] first, int[] second) {
        if (first.length != second.length)
            return false;

        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i])
                return false;
        }

        return true;
    }

    static boolean isDuck(int[] digits) {
        for (int digit : digits)
            if (digit == 0)
                return true;

        return false;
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
        int[] reverse = reverseDigits(digits);

        System.out.println("Palindrome: "
                + compareArrays(digits, reverse));
        System.out.println("Duck number: " + isDuck(digits));

        sc.close();
    }
}
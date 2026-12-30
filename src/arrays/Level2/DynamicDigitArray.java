package arrays.Level2;
import java.util.Scanner;

public class DynamicDigitArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String number = sc.next();

        int[] digits = new int[2];
        int count = 0;

        for (int i = 0; i < number.length(); i++) {
            char ch = number.charAt(i);

            if (!Character.isDigit(ch)) {
                System.out.println("Invalid number");
                sc.close();
                return;
            }

            if (count == digits.length) {
                int[] temp = new int[digits.length * 2];

                for (int j = 0; j < digits.length; j++) {
                    temp[j] = digits[j];
                }

                digits = temp;
            }

            digits[count++] = ch - '0';
        }

        System.out.println("Digits stored in array:");

        for (int i = 0; i < count; i++) {
            System.out.print(digits[i] + " ");
        }

        sc.close();
    }
}
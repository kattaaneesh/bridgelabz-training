package arrays.Level2;
import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String number = sc.next();

        int[] digits = new int[number.length()];

        for (int i = 0; i < digits.length; i++) {
            if (!Character.isDigit(number.charAt(i))) {
                System.out.println("Invalid number");
                sc.close();
                return;
            }

            digits[i] = number.charAt(i) - '0';
        }

        System.out.print("Reversed number: ");

        for (int i = digits.length - 1; i >= 0; i--) {
            System.out.print(digits[i]);
        }

        sc.close();
    }
}
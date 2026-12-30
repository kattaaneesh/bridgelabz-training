package arrays.Level2;
import java.util.Scanner;

public class LargestSecondLargestDigit {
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

        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] < largest && digits[i] > secondLargest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("No second-largest distinct digit");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        sc.close();
    }
}
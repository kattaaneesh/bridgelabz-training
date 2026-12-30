package methods.Level2;
import java.util.Scanner;

public class NumberArrayAnalysis {

    static int isPositive(int number) {
        if (number > 0)
            return 1;
        else if (number < 0)
            return -1;
        return 0;
    }

    static boolean isEven(int number) {
        return number % 2 == 0;
    }

    static int compare(int number1, int number2) {
        if (number1 > number2)
            return 1;
        else if (number1 < number2)
            return -1;
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        for (int number : numbers) {
            int result = isPositive(number);

            if (result == 1) {
                System.out.println(number + " is positive and "
                        + (isEven(number) ? "even" : "odd"));
            } else if (result == -1) {
                System.out.println(number + " is negative");
            } else {
                System.out.println(number + " is zero");
            }
        }

        int comparison = compare(numbers[0], numbers[4]);

        if (comparison == 1)
            System.out.println("First number is greater");
        else if (comparison == -1)
            System.out.println("Last number is greater");
        else
            System.out.println("First and last numbers are equal");

        sc.close();
    }
}
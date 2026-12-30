package methods.Level2;
import java.util.Scanner;

public class RecursiveNaturalSum {

    static long recursiveSum(int number) {
        if (number == 1)
            return 1;

        return number + recursiveSum(number - 1);
    }

    static long formulaSum(int number) {
        return (long) number * (number + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();

        if (number < 1) {
            System.out.println("Invalid input");
        } else {
            long recursiveResult = recursiveSum(number);
            long formulaResult = formulaSum(number);

            System.out.println("Recursive sum: " + recursiveResult);
            System.out.println("Formula sum: " + formulaResult);
            System.out.println("Results are equal: "
                    + (recursiveResult == formulaResult));
        }

        sc.close();
    }
}
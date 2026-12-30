package arrays.Level1;
import java.util.Scanner;

public class TableFromSixToNine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] table = new int[4];

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 6);
        }

        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " x " + (i + 6) + " = " + table[i]);
        }

        sc.close();
    }
}
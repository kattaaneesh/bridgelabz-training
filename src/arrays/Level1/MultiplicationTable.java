package arrays.Level1;
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] table = new int[10];

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 1);
        }

        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " x " + (i + 1) + " = " + table[i]);
        }

        sc.close();
    }
}
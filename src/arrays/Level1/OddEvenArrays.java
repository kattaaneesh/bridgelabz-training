package arrays.Level1;
import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter limit: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        int[] odd = new int[(n + 1) / 2];
        int[] even = new int[n / 2];

        int o = 0, e = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                even[e++] = i;
            } else {
                odd[o++] = i;
            }
        }

        System.out.println("Odd array:");
        for (int value : odd) {
            System.out.print(value + " ");
        }

        System.out.println("\nEven array:");
        for (int value : even) {
            System.out.print(value + " ");
        }

        sc.close();
    }
}
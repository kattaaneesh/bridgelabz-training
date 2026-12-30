import java.util.Scanner;

public class FactorsArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        int[] factors = new int[n];
        int count = 0;

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                factors[count++] = i;
            }
        }

        System.out.println("Factors:");
        for (int i = 0; i < count; i++) {
            System.out.print(factors[i] + " ");
        }

        sc.close();
    }
}
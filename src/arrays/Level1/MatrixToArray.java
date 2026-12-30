package arrays.Level1;
import java.util.Scanner;

public class MatrixToArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matrix = new int[2][3];
        int[] array = new int[6];

        System.out.println("Enter matrix elements:");

        int k = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
                array[k++] = matrix[i][j];
            }
        }

        System.out.println("One-dimensional array:");

        for (int value : array) {
            System.out.print(value + " ");
        }

        sc.close();
    }
}
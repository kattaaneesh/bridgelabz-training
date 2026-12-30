package methods.Level3;
import java.util.Scanner;

public class MatrixOperations {

    static int[][] createMatrix(int rows, int columns) {
        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 10);
            }
        }

        return matrix;
    }

    static int[][] add(int[][] a, int[][] b) {
        int rows = a.length;
        int columns = a[0].length;
        int[][] result = new int[rows][columns];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < columns; j++)
                result[i][j] = a[i][j] + b[i][j];

        return result;
    }

    static int[][] subtract(int[][] a, int[][] b) {
        int[][] result = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++)
                result[i][j] = a[i][j] - b[i][j];

        return result;
    }

    static int[][] multiply(int[][] a, int[][] b) {
        int[][] result = new int[a.length][b[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    static int[][] transpose(int[][] matrix) {
        int[][] result = new int[matrix[0].length][matrix.length];

        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[0].length; j++)
                result[j][i] = matrix[i][j];

        return result;
    }

    static double determinant2(int[][] a) {
        return a[0][0] * a[1][1] - a[0][1] * a[1][0];
    }

    static double determinant3(int[][] a) {
        return a[0][0] * (a[1][1] * a[2][2]
                - a[1][2] * a[2][1])
                - a[0][1] * (a[1][0] * a[2][2]
                - a[1][2] * a[2][0])
                + a[0][2] * (a[1][0] * a[2][1]
                - a[1][1] * a[2][0]);
    }

    static double[][] inverse2(int[][] a) {
        double det = determinant2(a);

        if (det == 0)
            return null;

        double[][] result = {
            {a[1][1] / det, -a[0][1] / det},
            {-a[1][0] / det, a[0][0] / det}
        };

        return result;
    }

    static double[][] inverse3(int[][] a) {
        double det = determinant3(a);

        if (det == 0)
            return null;

        double[][] result = new double[3][3];

        result[0][0] = (a[1][1] * a[2][2]
                - a[1][2] * a[2][1]) / det;

        result[0][1] = (a[0][2] * a[2][1]
                - a[0][1] * a[2][2]) / det;

        result[0][2] = (a[0][1] * a[1][2]
                - a[0][2] * a[1][1]) / det;

        result[1][0] = (a[1][2] * a[2][0]
                - a[1][0] * a[2][2]) / det;

        result[1][1] = (a[0][0] * a[2][2]
                - a[0][2] * a[2][0]) / det;

        result[1][2] = (a[0][2] * a[1][0]
                - a[0][0] * a[1][2]) / det;

        result[2][0] = (a[1][0] * a[2][1]
                - a[1][1] * a[2][0]) / det;

        result[2][1] = (a[0][1] * a[2][0]
                - a[0][0] * a[2][1]) / det;

        result[2][2] = (a[0][0] * a[1][1]
                - a[0][1] * a[1][0]) / det;

        return result;
    }

    static void display(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row)
                System.out.printf("%5d", value);
            System.out.println();
        }
    }

    static void display(double[][] matrix) {
        for (double[] row : matrix) {
            for (double value : row)
                System.out.printf("%10.2f", value);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows (2 or 3): ");
        int rows = sc.nextInt();

        System.out.print("Enter columns (2 or 3): ");
        int columns = sc.nextInt();

        if (rows < 2 || rows > 3 ||
                columns < 2 || columns > 3) {
            System.out.println("Only 2x2 and 3x3 matrices supported");
            sc.close();
            return;
        }

        int[][] a = createMatrix(rows, columns);
        int[][] b = createMatrix(rows, columns);

        System.out.println("\nMatrix A:");
        display(a);

        System.out.println("\nMatrix B:");
        display(b);

        System.out.println("\nAddition:");
        display(add(a, b));

        System.out.println("\nSubtraction:");
        display(subtract(a, b));

        System.out.println("\nTranspose of A:");
        display(transpose(a));

        if (columns == rows) {
            System.out.println("\nMultiplication:");
            display(multiply(a, b));

            double determinant = rows == 2
                    ? determinant2(a) : determinant3(a);

            System.out.println("\nDeterminant of A: " + determinant);

            double[][] inverse = rows == 2
                    ? inverse2(a) : inverse3(a);

            System.out.println("\nInverse of A:");

            if (inverse == null)
                System.out.println("Inverse does not exist");
            else
                display(inverse);
        } else {
            System.out.println("\nMultiplication requires compatible dimensions.");
            System.out.println("Determinant and inverse require square matrices.");
        }

        sc.close();
    }
}
package strings.Level1;
import java.util.Scanner;

public class StringCompare {

    static boolean compareStrings(String a, String b) {
        if (a.length() != b.length())
            return false;

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = sc.next();

        System.out.print("Enter second string: ");
        String second = sc.next();

        boolean result1 = compareStrings(first, second);
        boolean result2 = first.equals(second);

        System.out.println("Using charAt(): " + result1);
        System.out.println("Using equals(): " + result2);
        System.out.println("Both results match: " + (result1 == result2));

        sc.close();
    }
}
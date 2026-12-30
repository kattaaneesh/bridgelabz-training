package strings.Level1;
import java.util.Scanner;

public class StringSubstring {

    static String createSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }
        return result;
    }

    static boolean compare(String a, String b) {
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

        System.out.print("Enter text: ");
        String text = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid indexes");
        } else {
            String result1 = createSubstring(text, start, end);
            String result2 = text.substring(start, end);

            System.out.println("Using charAt(): " + result1);
            System.out.println("Using substring(): " + result2);
            System.out.println("Results match: " + compare(result1, result2));
        }

        sc.close();
    }
}
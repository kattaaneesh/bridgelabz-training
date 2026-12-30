package strings.Level1;
import java.util.Scanner;


public class StringUppercase {

    static String convertUppercase(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
            }

            result += ch;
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
        String text = sc.nextLine();

        String result1 = convertUppercase(text);
        String result2 = text.toUpperCase();

        System.out.println("User-defined: " + result1);
        System.out.println("Built-in: " + result2);
        System.out.println("Results match: " + compare(result1, result2));

        sc.close();
    }
}
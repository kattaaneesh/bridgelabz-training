package strings.Level1;
import java.util.Scanner;

public class IllegalArgumentDemo {

    static void generateException(String text) {
        int start = text.length();
        int end = 0;

        if (start > end) {
            throw new IllegalArgumentException("Start exceeds end");
        }

        System.out.println(text.substring(start, end));
    }

    static void handleException(String text) {
        try {
            generateException(text);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException handled");
        } catch (RuntimeException e) {
            System.out.println("Runtime exception handled");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.next();

        handleException(text);

        sc.close();
    }
}
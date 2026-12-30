package strings.Level1;
import java.util.Scanner;

public class StringIndexException {

    static void generateException(String text) {
        System.out.println(text.charAt(text.length()));
    }

    static void handleException(String text) {
        try {
            generateException(text);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("String index exception handled");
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
package strings.Level2;
import java.util.Scanner;

public class StringSplitCompare {

    static String[] splitWords(String text) {
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ' &&
                    i > 0 && text.charAt(i - 1) != ' ') {
                count++;
            }
        }

        if (text.length() > 0 &&
                text.charAt(text.length() - 1) != ' ') {
            count++;
        }

        String[] words = new String[count];
        String word = "";
        int index = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch != ' ') {
                word += ch;
            } else if (!word.isEmpty()) {
                words[index++] = word;
                word = "";
            }
        }

        if (!word.isEmpty()) {
            words[index] = word;
        }

        return words;
    }

    static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length)
            return false;

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i]))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String text = sc.nextLine().trim();

        if (text.isEmpty()) {
            System.out.println("No words entered");
            sc.close();
            return;
        }

        String[] userWords = splitWords(text);
        String[] builtInWords = text.split("\\s+");

        System.out.println("User-defined result:");
        for (String word : userWords)
            System.out.println(word);

        System.out.println("Built-in result:");
        for (String word : builtInWords)
            System.out.println(word);

        System.out.println("Results match: " +
                compareArrays(userWords, builtInWords));

        sc.close();
    }
}
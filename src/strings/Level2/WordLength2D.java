package strings.Level2;
import java.util.Scanner;

public class WordLength2D {

    static String[][] getWordDetails(String text) {
        String[] words = text.trim().split("\\s+");
        String[][] details = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            details[i][0] = words[i];
            details[i][1] = String.valueOf(words[i].length());
        }

        return details;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String text = sc.nextLine();

        if (text.trim().isEmpty()) {
            System.out.println("No words entered");
            sc.close();
            return;
        }

        String[][] result = getWordDetails(text);

        System.out.println("Word\tLength");

        for (int i = 0; i < result.length; i++) {
            int length = Integer.parseInt(result[i][1]);
            System.out.println(result[i][0] + "\t" + length);
        }

        sc.close();
    }
}
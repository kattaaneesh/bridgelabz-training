package strings.Level2;
import java.util.Scanner;

public class ShortestLongestWord {

    static String[] findWords(String text) {
        return text.trim().split("\\s+");
    }

    static int[] findShortestLongest(String[] words) {
        int shortest = 0;
        int longest = 0;

        for (int i = 1; i < words.length; i++) {
            if (words[i].length() < words[shortest].length())
                shortest = i;

            if (words[i].length() > words[longest].length())
                longest = i;
        }

        return new int[]{shortest, longest};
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

        String[] words = findWords(text);
        int[] result = findShortestLongest(words);

        System.out.println("Shortest word: " + words[result[0]]);
        System.out.println("Longest word: " + words[result[1]]);

        sc.close();
    }
}
package strings.Level3;
import java.util.Scanner;

public class DeckOfCards {

    static String[] suits = {
        "Hearts", "Diamonds", "Clubs", "Spades"
    };

    static String[] ranks = {
        "2", "3", "4", "5", "6", "7",
        "8", "9", "10", "Jack", "Queen", "King", "Ace"
    };

    static String[] createDeck() {
        String[] deck = new String[52];
        int index = 0;

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                deck[index++] = ranks[j] + " of " + suits[i];
            }
        }

        return deck;
    }

    static String[] shuffleDeck(String[] deck) {
        for (int i = 0; i < deck.length; i++) {
            int random = i +
                    (int) (Math.random() * (deck.length - i));

            String temp = deck[i];
            deck[i] = deck[random];
            deck[random] = temp;
        }

        return deck;
    }

    static String[][] distributeCards(
            String[] deck, int numberOfCards, int players) {

        if (numberOfCards > deck.length ||
                numberOfCards <= 0 ||
                players <= 0 ||
                numberOfCards % players != 0) {
            return null;
        }

        int cardsPerPlayer = numberOfCards / players;
        String[][] playerCards =
                new String[players][cardsPerPlayer];

        int index = 0;

        for (int i = 0; i < players; i++) {
            for (int j = 0; j < cardsPerPlayer; j++) {
                playerCards[i][j] = deck[index++];
            }
        }

        return playerCards;
    }

    static void displayCards(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("\nPlayer " + (i + 1) + ":");

            for (int j = 0; j < players[i].length; j++) {
                System.out.println(players[i][j]);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of cards to distribute: ");
        int numberOfCards = sc.nextInt();

        System.out.print("Enter number of players: ");
        int players = sc.nextInt();

        String[] deck = createDeck();
        deck = shuffleDeck(deck);

        String[][] result =
                distributeCards(deck, numberOfCards, players);

        if (result == null) {
            System.out.println(
                    "Invalid distribution. Cards must be divisible equally among players.");
        } else {
            displayCards(result);
        }

        sc.close();
    }
}
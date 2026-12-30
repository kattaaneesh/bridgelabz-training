package strings.Level2;
import java.util.Scanner;

public class RockPaperScissors {

    static String computerChoice() {
        String[] choices = {"Rock", "Paper", "Scissors"};
        int index = (int) (Math.random() * 3);
        return choices[index];
    }

    static String findWinner(String player, String computer) {
        if (player.equals(computer))
            return "Draw";

        if ((player.equals("Rock") && computer.equals("Scissors")) ||
            (player.equals("Paper") && computer.equals("Rock")) ||
            (player.equals("Scissors") && computer.equals("Paper")))
            return "Player";

        return "Computer";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number");
            sc.close();
            return;
        }

        String[] choices = {"Rock", "Paper", "Scissors"};
        String[][] results = new String[n][3];

        int playerWins = 0;
        int computerWins = 0;
        int draws = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("1.Rock  2.Paper  3.Scissors");
            System.out.print("Your choice: ");

            int choice = sc.nextInt();

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice. Try again.");
                i--;
                continue;
            }

            String player = choices[choice - 1];
            String computer = computerChoice();
            String winner = findWinner(player, computer);

            results[i][0] = player;
            results[i][1] = computer;
            results[i][2] = winner;

            if (winner.equals("Player"))
                playerWins++;
            else if (winner.equals("Computer"))
                computerWins++;
            else
                draws++;
        }

        System.out.println("\nPlayer\tComputer\tWinner");

        for (int i = 0; i < n; i++)
            System.out.println(results[i][0] + "\t" +
                    results[i][1] + "\t\t" + results[i][2]);

        System.out.println("Player wins: " + playerWins);
        System.out.println("Computer wins: " + computerWins);
        System.out.println("Draws: " + draws);

        System.out.printf("Player winning percentage: %.2f%%%n",
                playerWins * 100.0 / n);

        System.out.printf("Computer winning percentage: %.2f%%%n",
                computerWins * 100.0 / n);

        sc.close();
    }
}
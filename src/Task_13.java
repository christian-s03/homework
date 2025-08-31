import java.util.Random;
import java.util.Scanner;

public class Task_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Player 1 move(k = kamień, p = papier, n = nożyce ): ");
        char player = sc.next().charAt(0);

        char[] move = {'k', 'p', 'n'};
        char bot = move[random.nextInt(move.length)];
        System.out.println("Bot move: " + bot);


        if (player == bot) {
            System.out.println("Draw");
        } else if ((player == 'k' && bot == 'n') ||
                (player == 'p' && bot == 'k') ||
                (player == 'n' && bot == 'p')) {
            System.out.println("Player won!");
        } else if ((player == 'k' && bot == 'p') ||
                (player == 'p' && bot == 'n') ||
                (player == 'n' && bot == 'k')) {
            System.out.println("Bot won!");
        } else {
//            System.out.println("Uncorrect move!");       ( Poprawka na zajeciach )
            System.err.println("Uncorrect move!");
        }
    }
}

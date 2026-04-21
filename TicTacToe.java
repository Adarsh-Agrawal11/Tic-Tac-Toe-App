import java.util.Random;

public class TicTacToe {

    static char playerSymbol;
    static char computerSymbol;
    static boolean isPlayerTurn;

    public static void main(String[] args) {
        toss();
    }

    static void toss() {
        Random rand = new Random();
        int result = rand.nextInt(2); // 0 or 1

        if (result == 0) {
            // Player starts
            playerSymbol = 'X';
            computerSymbol = 'O';
            isPlayerTurn = true;

            System.out.println("You won the toss!");
            System.out.println("You are X. You will start first.");

        } else {
            // Computer starts
            computerSymbol = 'X';
            playerSymbol = 'O';
            isPlayerTurn = false;

            System.out.println("Computer won the toss!");
            System.out.println("Computer is X and will start first.");
            System.out.println("You are O.");
        }
    }
}
import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static char playerSymbol;
    static char computerSymbol;
    static boolean isPlayerTurn;

    static Scanner sc = new Scanner(System.in);
    static Random rand = new Random();

    public static void main(String[] args) {

        initializeBoard();   // UC1
        toss();              // UC2
        printBoard();

        int slot = getUserInput();      // UC3
        int[] pos = getRowCol(slot);    // UC4

        int row = pos[0];
        int col = pos[1];

        // UC5 validation
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            System.out.println("Move accepted.");
        } else {
            System.out.println("Invalid move. Cell is occupied or out of bounds.");
        }

        printBoard();
    }

    // UC1
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // UC2
    static void toss() {
        int result = rand.nextInt(2);

        if (result == 0) {
            playerSymbol = 'X';
            computerSymbol = 'O';
            isPlayerTurn = true;
            System.out.println("You won the toss! You are X.");
        } else {
            playerSymbol = 'O';
            computerSymbol = 'X';
            isPlayerTurn = false;
            System.out.println("Computer won the toss! You are O.");
        }
    }

    // UC3
    static int getUserInput() {
        int slot;

        while (true) {
            System.out.print("Enter slot (1-9): ");

            if (sc.hasNextInt()) {
                slot = sc.nextInt();

                if (slot >= 1 && slot <= 9) {
                    return slot;
                } else {
                    System.out.println("Invalid range.");
                }
            } else {
                System.out.println("Invalid input.");
                sc.next();
            }
        }
    }

    // UC4
    static int[] getRowCol(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;

        return new int[]{row, col};
    }

    // UC5
    static boolean isValidMove(int row, int col) {
        // boundary check
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // empty cell check
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}
import java.util.Scanner;

public class TicTacToe {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int slot = getUserInput();
        System.out.println("You entered slot: " + slot);
    }

    // UC3: Read slot input (1–9)
    static int getUserInput() {
        int slot;

        while (true) {
            System.out.print("Enter a slot number (1-9): ");
            
            if (sc.hasNextInt()) {
                slot = sc.nextInt();

                if (slot >= 1 && slot <= 9) {
                    return slot;
                } else {
                    System.out.println("Invalid input. Enter a number between 1 and 9.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); // clear wrong input
            }
        }
    }
}
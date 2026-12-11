import java.util.Scanner;
import java.util.Random;
public class Battleship {
    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        char[][] playerBoard = new char[10][10];
        char[][] computerBoard = new char[10][10];

        // Fill both boards with water
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                playerBoard[i][j] = '~';
                computerBoard[i][j] = '~';
            }
        }

        // Player places 3 ships
        System.out.println("Place your 3 ships.");

        for (int i = 0; i < 3; i++) {
            int row, col;

            while (true) {
                System.out.print("Enter row (0-9): ");
                row = input.nextInt();

                System.out.print("Enter column (0-9): ");
                col = input.nextInt();

                if (row < 0 || row > 9 || col < 0 || col > 9) {
                    System.out.println("Invalid coordinates!");
                } else if (playerBoard[row][col] == 'S') {
                    System.out.println("This place is already occupied!");
                } else {
                    playerBoard[row][col] = 'S';
                    break;
                }
            }
        }

        // Computer places 3 ships randomly
        for (int i = 0; i < 3; i++) {
            int row, col;

            do {
                row = random.nextInt(10);
                col = random.nextInt(10);
            } while (computerBoard[row][col] == 'S');

            computerBoard[row][col] = 'S';
        }

        int playerShips = 3;
        int computerShips = 3;
        int playerShots = 0;
        int computerShots = 0;

        // Main game
        while (playerShips > 0 && computerShips > 0) {

            System.out.println("\nYOUR BOARD:");
            printBoard(playerBoard, false);

            System.out.println("\nCOMPUTER BOARD:");
            printBoard(computerBoard, true);

            // Player turn
            int row, col;

            while (true) {

                System.out.println("\nYour shot:");

                System.out.print("Row: ");
                row = input.nextInt();

                System.out.print("Column: ");
                col = input.nextInt();

                if (row < 0 || row > 9 || col < 0 || col > 9) {
                    System.out.println("Invalid coordinates!");
                } else if (computerBoard[row][col] == 'X'
                        || computerBoard[row][col] == 'o') {
                    System.out.println("You already shot here!");
                } else {
                    break;
                }
            }

            playerShots++;

            if (computerBoard[row][col] == 'S') {
                System.out.println("Hit!");
                computerBoard[row][col] = 'X';
                computerShips--;
            } else {
                System.out.println("Miss!");
                computerBoard[row][col] = 'o';
            }

            if (computerShips == 0) {
                break;
            }

            // Computer turn
            System.out.println("\nComputer's turn:");

            do {
                row = random.nextInt(10);
                col = random.nextInt(10);
            } while (playerBoard[row][col] == 'X'
                    || playerBoard[row][col] == 'o');

            computerShots++;

            if (playerBoard[row][col] == 'S') {
                System.out.println("Computer hit your ship!");
                playerBoard[row][col] = 'X';
                playerShips--;
            } else {
                System.out.println("Computer missed!");
                playerBoard[row][col] = 'o';
            }
        }

        // Game result
        System.out.println("\nFINAL RESULTS:");

        System.out.println("YOUR BOARD:");
        printBoard(playerBoard, false);

        System.out.println("COMPUTER BOARD:");
        printBoard(computerBoard, true);

        if (computerShips == 0) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }

        System.out.println("Your valid shots: " + playerShots);
        System.out.println("Computer shots: " + computerShots);
    }

    // Method to print the board
    public static void printBoard(char[][] board, boolean hideShips) {

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 10; j++) {

                if (hideShips && board[i][j] == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }

            System.out.println();
        }
    }
}

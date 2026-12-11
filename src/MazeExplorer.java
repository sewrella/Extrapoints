import java.util.Scanner;
public class MazeExplorer {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create the maze
        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 1, 0, 1},
                {1, 1, 1, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 2, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };

        // Starting position
        int playerRow = 1;
        int playerCol = 1;

        int moves = 0;

        boolean playing = true;

        System.out.println("Welcome to Maze Explorer!");
        System.out.println("P = Player");
        System.out.println("# = Wall");
        System.out.println(". = Path");
        System.out.println("E = Exit");

        // Main game loop
        while (playing && maze[playerRow][playerCol] != 2) {

            // Display maze
            System.out.println("\nCurrent maze:");

            for (int i = 0; i < maze.length; i++) {

                for (int j = 0; j < maze[i].length; j++) {

                    if (i == playerRow && j == playerCol) {
                        System.out.print("P ");
                    } else if (maze[i][j] == 1) {
                        System.out.print("# ");
                    } else if (maze[i][j] == 2) {
                        System.out.print("E ");
                    } else {
                        System.out.print(". ");
                    }
                }

                System.out.println();
            }

            System.out.println("Successful moves: " + moves);

            // Get player command
            System.out.print("Move (up/down/left/right/exit): ");

            String command = input.nextLine().toLowerCase();

            int newRow = playerRow;
            int newCol = playerCol;

            // Check command
            if (command.equals("up")) {
                newRow--;
            } else if (command.equals("down")) {
                newRow++;
            } else if (command.equals("left")) {
                newCol--;
            } else if (command.equals("right")) {
                newCol++;
            } else if (command.equals("exit")) {
                playing = false;
                break;
            } else {
                System.out.println("Invalid command!");
                continue;
            }

            // Check boundaries
            if (newRow < 0 || newRow >= maze.length ||
                    newCol < 0 || newCol >= maze[0].length) {

                System.out.println("You cannot go outside the maze!");

            } else if (maze[newRow][newCol] == 1) {

                System.out.println("There is a wall!");

            } else {

                // Update player position
                playerRow = newRow;
                playerCol = newCol;

                moves++;

                System.out.println("You moved successfully!");
            }
        }

        // Game result
        System.out.println("\nGame Over!");

        if (maze[playerRow][playerCol] == 2) {
            System.out.println("Congratulations! You found the exit!");
        } else {
            System.out.println("You left the game.");
        }

        System.out.println("Total successful moves: " + moves);
    }
}

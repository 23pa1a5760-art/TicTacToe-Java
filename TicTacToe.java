import java.util.Scanner;

public class TicTacToe {

    // 3x3 game board
    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== TIC TAC TOE GAME =====");
        System.out.println("Instructions:");
        System.out.println("1. This is a 2-player game.");
        System.out.println("2. Player 1 uses X, Player 2 uses O.");
        System.out.println("3. Enter row and column (0 to 2). Example: 1 2");
        System.out.println("============================");

        boolean playAgain;

        do {
            initializeBoard();
            playGame();
            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("Thanks for playing Tic Tac Toe!");
        sc.close();
    }

    // Initialize board with empty spaces
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Main game logic
    static void playGame() {
        char currentPlayer = 'X';
        boolean gameEnded = false;
        int moves = 0;

        while (!gameEnded) {
            displayBoard();
            System.out.println("Player " + currentPlayer + "'s turn");
            int row, col;

            while (true) {
                System.out.print("Enter row and column: ");
                row = sc.nextInt();
                col = sc.nextInt();

                // Input validation
                if (row < 0 || row > 2 || col < 0 || col > 2) {
                    System.out.println("Invalid input! Row and column must be between 0 and 2.");
                } else if (board[row][col] != ' ') {
                    System.out.println("Cell already occupied! Choose another cell.");
                } else {
                    break;
                }
            }

            board[row][col] = currentPlayer;
            moves++;

            // Check win
            if (checkWinner(currentPlayer)) {
                displayBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                gameEnded = true;
            }
            // Check draw
            else if (moves == 9) {
                displayBoard();
                System.out.println("It's a DRAW!");
                gameEnded = true;
            }
            // Switch player
            else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Display board
    static void displayBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2)
                    System.out.print(" | ");
            }
            System.out.println();
            if (i < 2)
                System.out.println(" ---+---+---");
        }
        System.out.println();
    }

    // Check winner
    static boolean checkWinner(char player) {

        // Rows & columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                    (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }

        // Diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
                (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
            return true;
        }

        return false;
    }

    // Ask to play again
    static boolean askPlayAgain() {
        System.out.print("Do you want to play again? (yes/no): ");
        String choice = sc.next();
        return choice.equalsIgnoreCase("yes");
    }
}

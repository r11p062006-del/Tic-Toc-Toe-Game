import java.util.Scanner;

public class TicTacToe {
    // Game board representation
    private static char[][] board = new char[3][3];
    private static char currentPlayer = 'X';
    private static boolean gameActive = true;
    private static int scoreX = 0;
    private static int scoreO = 0;
    private static int ties = 0;

    // ANSI color codes for better console visualization
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String BLUE = "\u001B[34m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String PURPLE = "\u001B[35m";
    private static final String BOLD = "\u001B[1m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        // Clear screen
        clearScreen();

        // Display welcome message and instructions
        showWelcomeScreen();
        showInstructions();

        // Wait for player to be ready
        System.out.print("\n" + YELLOW + BOLD + "Press Enter to start the game..." + RESET);
        scanner.nextLine();

        while (playAgain) {
            initializeBoard();
            gameActive = true;
            currentPlayer = 'X';

            while (gameActive) {
                clearScreen();
                displayBoard();
                showQuickHelp();

                // Try to get a valid move
                if (!getPlayerMove(scanner)) {
                    // If player wants to quit or see help
                    continue;
                }

                checkGameStatus();
                if (gameActive) {
                    switchPlayer();
                }
            }

            // Ask if players want to play again
            System.out.print("\n" + CYAN + BOLD + "Play again? (Y/N): " + RESET);
            String response = scanner.next().toUpperCase();
            scanner.nextLine(); // Clear the buffer

            if (!response.equals("Y")) {
                playAgain = false;
            }
        }

        // Display final scores before exiting
        clearScreen();
        displayFinalScores();
        System.out.println("\n" + GREEN + BOLD + "Thanks for playing! Goodbye!" + RESET);
        scanner.close();
    }

    // Clear the console screen
    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Show welcome screen
    private static void showWelcomeScreen() {
        System.out.println(CYAN + "╔══════════════════════════════════╗" + RESET);
        System.out.println(YELLOW + BOLD + "       WELCOME TO TIC TAC TOE!" + RESET);
        System.out.println(CYAN + "╚══════════════════════════════════╝\n" + RESET);
    }

    // Show detailed instructions
    private static void showInstructions() {
        System.out.println(PURPLE + BOLD + "🎮 HOW TO PLAY:\n" + RESET);
        System.out.println("1. " + YELLOW + "The board has 9 positions numbered 1-9" + RESET);
        System.out.println("   ┌───┬───┬───┐");
        System.out.println("   │ 1 │ 2 │ 3 │");
        System.out.println("   ├───┼───┼───┤");
        System.out.println("   │ 4 │ 5 │ 6 │");
        System.out.println("   ├───┼───┼───┤");
        System.out.println("   │ 7 │ 8 │ 9 │");
        System.out.println("   └───┴───┴───┘");
        System.out.println("\n2. " + YELLOW + "Players take turns entering a number 1-9" + RESET);
        System.out.println("3. " + YELLOW + "First to get 3 in a row (any direction) wins!" + RESET);
        System.out.println("\n" + GREEN + "💡 TIP: Type 'H' during game for help, 'Q' to quit" + RESET);
    }

    // Show quick help during the game
    private static void showQuickHelp() {
        System.out.println("\n" + CYAN + "┌──────────────────────────────────┐" + RESET);
        System.out.println(CYAN + "│ " + YELLOW + "QUICK CONTROLS:" + RESET + "                   │");
        System.out.println(CYAN + "│ • Enter " + GREEN + "1-9" + CYAN + " to make a move       │" + RESET);
        System.out.println(CYAN + "│ • Enter " + GREEN + "H" + CYAN + " for help               │" + RESET);
        System.out.println(CYAN + "│ • Enter " + RED + "Q" + CYAN + " to quit game            │" + RESET);
        System.out.println(CYAN + "└──────────────────────────────────┘" + RESET);
    }

    // Initialize the game board with empty cells
    private static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = ' ';
            }
        }
    }

    // Display the current game board with colors and numbered positions
    private static void displayBoard() {
        // Show current score
        System.out.println(PURPLE + BOLD + "SCORE: " + RESET +
                RED + "X: " + scoreX + RESET + " | " +
                BLUE + "O: " + scoreO + RESET + " | " +
                "Ties: " + ties);

        // Show whose turn it is
        System.out.println("\n" + YELLOW + BOLD + "Player " +
                (currentPlayer == 'X' ? RED + "X" : BLUE + "O") +
                YELLOW + "'s turn" + RESET);

        // Display the board with cell numbers
        System.out.println("\n" + CYAN + "     Positions Reference" + RESET);
        System.out.println("      1 │ 2 │ 3 ");
        System.out.println("     ───┼───┼───");
        System.out.println("      4 │ 5 │ 6 ");
        System.out.println("     ───┼───┼───");
        System.out.println("      7 │ 8 │ 9 ");

        System.out.println("\n" + PURPLE + BOLD + "   Current Game Board" + RESET);
        System.out.println("     ┌───┬───┬───┐");

        for (int row = 0; row < 3; row++) {
            System.out.print("     │ ");
            for (int col = 0; col < 3; col++) {
                char cell = board[row][col];
                String coloredCell;

                if (cell == 'X') {
                    coloredCell = RED + BOLD + "X" + RESET;
                } else if (cell == 'O') {
                    coloredCell = BLUE + BOLD + "O" + RESET;
                } else {
                    // Show position number for empty cells
                    int pos = row * 3 + col + 1;
                    coloredCell = GREEN + String.valueOf(pos) + RESET;
                }

                System.out.print(coloredCell + " │ ");
            }

            if (row < 2) {
                System.out.println("\n     ├───┼───┼───┤");
            } else {
                System.out.println("\n     └───┴───┴───┘");
            }
        }
    }

    // Get player move with simplified input (single number 1-9)
    private static boolean getPlayerMove(Scanner scanner) {
        boolean validMove = false;

        while (!validMove) {
            System.out.print("\n" + YELLOW + BOLD + "Enter position (1-9) or command: " + RESET);

            if (!scanner.hasNextLine()) {
                return false;
            }

            String input = scanner.nextLine().trim().toUpperCase();

            // Check for commands first
            if (input.equals("H") || input.equals("HELP")) {
                clearScreen();
                showInstructions();
                System.out.print("\n" + YELLOW + BOLD + "Press Enter to return to game..." + RESET);
                scanner.nextLine();
                clearScreen();
                displayBoard();
                showQuickHelp();
                continue;
            }

            if (input.equals("Q") || input.equals("QUIT")) {
                System.out.println("\n" + RED + "Game ended. Final scores:" + RESET);
                displayFinalScores();
                System.exit(0);
            }

            // Try to parse as a position number
            try {
                int position = Integer.parseInt(input);

                if (position < 1 || position > 9) {
                    System.out.println(RED + "Please enter a number between 1 and 9!" + RESET);
                    continue;
                }

                // Convert position to row and column
                int row = (position - 1) / 3;
                int col = (position - 1) % 3;

                if (board[row][col] != ' ') {
                    System.out.println(RED + "Position " + position + " is already taken! Choose another." + RESET);
                    System.out.println(GREEN + "Available positions: " + getAvailablePositions() + RESET);
                } else {
                    // Valid move - place the player's symbol
                    board[row][col] = currentPlayer;
                    validMove = true;
                }

            } catch (NumberFormatException e) {
                System.out.println(RED + "Invalid input! Please enter a number 1-9, 'H' for help, or 'Q' to quit." + RESET);
            }
        }

        return true;
    }

    // Get a string of available positions
    private static String getAvailablePositions() {
        StringBuilder available = new StringBuilder();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == ' ') {
                    int pos = row * 3 + col + 1;
                    available.append(pos).append(" ");
                }
            }
        }
        return available.toString().trim();
    }

    // Switch to the other player
    private static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // Check if the game has been won or tied
    private static void checkGameStatus() {
        // Check for a win
        if (checkWin()) {
            clearScreen();
            displayBoard();
            System.out.println("\n" + GREEN + "╔══════════════════════════════════╗" + RESET);
            System.out.println(GREEN + "║   " + YELLOW + BOLD + "🎉 PLAYER " +
                    (currentPlayer == 'X' ? RED + "X" : BLUE + "O") +
                    YELLOW + " WINS! 🎉" + RESET + GREEN + "   ║" + RESET);
            System.out.println(GREEN + "╚══════════════════════════════════╝" + RESET);

            // Update score
            if (currentPlayer == 'X') {
                scoreX++;
            } else {
                scoreO++;
            }

            gameActive = false;
            return;
        }

        // Check for a tie
        if (isBoardFull()) {
            clearScreen();
            displayBoard();
            System.out.println("\n" + YELLOW + "╔══════════════════════════════════╗" + RESET);
            System.out.println(YELLOW + "║        " + PURPLE + BOLD + "🤝 IT'S A TIE! 🤝" + RESET + YELLOW + "        ║" + RESET);
            System.out.println(YELLOW + "╚══════════════════════════════════╝" + RESET);

            ties++;
            gameActive = false;
        }
    }

    // Check if the current player has won
    private static boolean checkWin() {
        // Check rows
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == currentPlayer &&
                    board[row][1] == currentPlayer &&
                    board[row][2] == currentPlayer) {
                return true;
            }
        }

        // Check columns
        for (int col = 0; col < 3; col++) {
            if (board[0][col] == currentPlayer &&
                    board[1][col] == currentPlayer &&
                    board[2][col] == currentPlayer) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] == currentPlayer &&
                board[1][1] == currentPlayer &&
                board[2][2] == currentPlayer) {
            return true;
        }

        if (board[0][2] == currentPlayer &&
                board[1][1] == currentPlayer &&
                board[2][0] == currentPlayer) {
            return true;
        }

        return false;
    }

    // Check if the board is full (tie condition)
    private static boolean isBoardFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    // Display final scores when the game ends
    private static void displayFinalScores() {
        System.out.println("\n" + CYAN + "╔══════════════════════════════════╗" + RESET);
        System.out.println(CYAN + "║        " + YELLOW + BOLD + "FINAL SCORES" + RESET + CYAN + "        ║" + RESET);
        System.out.println(CYAN + "╠══════════════════════════════════╣" + RESET);
        System.out.println(CYAN + "║ " + RED + "      Player X: " + scoreX + " wins" + RESET + CYAN + "      ║" + RESET);
        System.out.println(CYAN + "║ " + BLUE + "      Player O: " + scoreO + " wins" + RESET + CYAN + "      ║" + RESET);
        System.out.println(CYAN + "║ " + "           Ties: " + ties + "          ║" + RESET);
        System.out.println(CYAN + "╚══════════════════════════════════╝" + RESET);

        // Determine overall winner
        if (scoreX > scoreO) {
            System.out.println("\n" + RED + BOLD + "   🏆 PLAYER X IS THE OVERALL WINNER! 🏆" + RESET);
        } else if (scoreO > scoreX) {
            System.out.println("\n" + BLUE + BOLD + "   🏆 PLAYER O IS THE OVERALL WINNER! 🏆" + RESET);
        } else {
            System.out.println("\n" + YELLOW + BOLD + "   🤝 IT'S A DRAW OVERALL! 🤝" + RESET);
        }
    }
}

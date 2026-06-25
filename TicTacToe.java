import java.util.Scanner;

public class TicTacToe {

    static char[][] board;
    static char currentPlayer;
    static int xWins = 0;
    static int oWins = 0;
    static int draws = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean playAgain = true;

        while (playAgain) {

            initializeBoard();
            currentPlayer = 'X';

            while (true) {

                printBoard();

                System.out.print("Player " + currentPlayer + " enter position (1-9): ");

                int position;

                try {
                    position = sc.nextInt();
                } catch (Exception e) {
                    System.out.println("Invalid input! Enter a number.");
                    sc.nextLine();
                    continue;
                }

                if (!makeMove(position)) {
                    System.out.println("Invalid move! Try again.");
                    continue;
                }

                if (checkWinner()) {

                    printBoard();

                    System.out.println("\n🎉 Player " + currentPlayer + " Wins!");

                    if (currentPlayer == 'X')
                        xWins++;
                    else
                        oWins++;

                    break;
                }

                if (isDraw()) {

                    printBoard();

                    System.out.println("\n🤝 Match Draw!");

                    draws++;
                    break;
                }

                changePlayer();
            }

            printScoreBoard();

            System.out.print("\nDo you want to play again? (Y/N): ");
            char choice = sc.next().toUpperCase().charAt(0);

            if (choice != 'Y') {
                playAgain = false;
            }
        }

        System.out.println("\nThanks for playing!");
        sc.close();
    }

    static void initializeBoard() {

        board = new char[][]{
                {'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'}
        };
    }

    static void printBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            System.out.println("+---+---+---+");
            System.out.println("| " + board[i][0] + " | "
                    + board[i][1] + " | "
                    + board[i][2] + " |");
        }

        System.out.println("+---+---+---+");
        System.out.println();
    }

    static boolean makeMove(int position) {

        if (position < 1 || position > 9)
            return false;

        int row = (position - 1) / 3;
        int col = (position - 1) % 3;

        if (board[row][col] == 'X' || board[row][col] == 'O')
            return false;

        board[row][col] = currentPlayer;

        return true;
    }

    static void changePlayer() {

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    static boolean checkWinner() {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == currentPlayer &&
                board[i][1] == currentPlayer &&
                board[i][2] == currentPlayer)
                return true;

            if (board[0][i] == currentPlayer &&
                board[1][i] == currentPlayer &&
                board[2][i] == currentPlayer)
                return true;
        }

        if (board[0][0] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][2] == currentPlayer)
            return true;

        if (board[0][2] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][0] == currentPlayer)
            return true;

        return false;
    }

    static boolean isDraw() {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] != 'X' &&
                    board[i][j] != 'O')
                    return false;
            }
        }

        return true;
    }

    static void printScoreBoard() {

        System.out.println("\n========== SCOREBOARD ==========");
        System.out.println("Player X Wins : " + xWins);
        System.out.println("Player O Wins : " + oWins);
        System.out.println("Draw Matches  : " + draws);
        System.out.println("================================");
    }
}
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char player = 'X';
        boolean gameOver = false;

        System.out.println("TIC-TAC-TOE GAME");

        while (!gameOver) {

            printBoard();

            System.out.print("Player " + player + ", enter your position (1-9): ");
            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position! Enter a number from 1 to 9.");
                continue;
            }

            int row = (position - 1) / 3;
            int column = (position - 1) % 3;

            if (board[row][column] == 'X' || board[row][column] == 'O') {
                System.out.println("Position already taken! Choose another position.");
                continue;
            }

            board[row][column] = player;

            if (checkWinner()) {
                printBoard();
                System.out.println("Player " + player + " wins!");
                gameOver = true;
            } else if (checkDraw()) {
                printBoard();
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                if (player == 'X') {
                    player = 'O';
                } else {
                    player = 'X';
                }
            }
        }

        sc.close();
    }

    static void printBoard() {

        System.out.println();
        System.out.println(" " + board[0][0] + " | " + board[0][1] + " | " + board[0][2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[1][0] + " | " + board[1][1] + " | " + board[1][2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[2][0] + " | " + board[2][1] + " | " + board[2][2]);
        System.out.println();
    }

    static boolean checkWinner() {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return true;
            }

            if (board[0][i] == board[1][i] &&
                board[1][i] == board[2][i]) {
                return true;
            }
        }

        if (board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
            return true;
        }

        if (board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {
            return true;
        }

        return false;
    }

    static boolean checkDraw() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j] != 'X' && board[i][j] != 'O') {
                    return false;
                }
            }
        }

        return true;
    }
}
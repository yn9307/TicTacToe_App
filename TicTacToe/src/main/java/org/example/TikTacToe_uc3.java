package org.example;
 import java.util.Scanner;

public class TikTacToe_uc3 {

    static char[] board = {'1','2','3','4','5','6','7','8','9'};
    static char currentPlayer = 'X';

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean gameEnded = false;

        System.out.println("=== TIC TAC TOE ===");

        while (!gameEnded) {
            printBoard();

            int slot = getUserSlot(sc);

            if (isValidMove(slot)) {
                board[slot - 1] = currentPlayer;

                if (checkWin()) {
                    printBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameEnded = true;
                } else if (isDraw()) {
                    printBoard();
                    System.out.println("Game is a draw!");
                    gameEnded = true;
                } else {
                    switchPlayer();
                }

            } else {
                System.out.println("Invalid move! Try again.");
            }
        }

        sc.close();
    }

    // 🔹 Print Board
    static void printBoard() {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---|---|---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---|---|---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    // 🔹 Get User Input
    static int getUserSlot(Scanner sc) {
        int slot;

        while (true) {
            System.out.print("Player " + currentPlayer + ", enter slot (1-9): ");

            if (sc.hasNextInt()) {
                slot = sc.nextInt();

                if (slot >= 1 && slot <= 9) {
                    return slot;
                } else {
                    System.out.println("Enter a number between 1 and 9.");
                }

            } else {
                System.out.println("Invalid input! Enter a number.");
                sc.next(); // clear invalid input
            }
        }
    }

    // 🔹 Validate Move
    static boolean isValidMove(int slot) {
        return board[slot - 1] != 'X' && board[slot - 1] != 'O';
    }

    // 🔹 Check Win
    static boolean checkWin() {
        int[][] winPositions = {
                {0,1,2}, {3,4,5}, {6,7,8}, // rows
                {0,3,6}, {1,4,7}, {2,5,8}, // cols
                {0,4,8}, {2,4,6}           // diagonals
        };

        for (int[] pos : winPositions) {
            if (board[pos[0]] == currentPlayer &&
                    board[pos[1]] == currentPlayer &&
                    board[pos[2]] == currentPlayer) {
                return true;
            }
        }
        return false;
    }

    // 🔹 Check Draw
    static boolean isDraw() {
        for (char c : board) {
            if (c != 'X' && c != 'O') {
                return false;
            }
        }
        return true;
    }

    // 🔹 Switch Player
    static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
}

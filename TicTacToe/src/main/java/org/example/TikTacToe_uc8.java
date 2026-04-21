package org.example;

import java.util.Random;
import java.util.Scanner;

public class TikTacToe_uc8{

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    static char human = 'X';
    static char computer = 'O';

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== TIC TAC TOE ===");

        while (!gameOver) {
            printBoard();

            if (isHumanTurn) {
                humanMove(sc);
            } else {
                computerMove();
            }

            if (checkWin()) {
                printBoard();
                if (isHumanTurn)
                    System.out.println("Human wins!");
                else
                    System.out.println("Computer wins!");
                gameOver = true;
            } else if (isDraw()) {
                printBoard();
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                isHumanTurn = !isHumanTurn; // switch turn
            }
        }

        sc.close();
    }

    // Human move
    static void humanMove(Scanner sc) {
        int slot, row, col;

        while (true) {
            System.out.print("Enter slot (1-9): ");
            slot = sc.nextInt();

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                board[row][col] = human;
                break;
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
    }

    // Computer move (random)
    static void computerMove() {
        Random rand = new Random();
        int row, col;

        while (true) {
            int slot = rand.nextInt(9) + 1;

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                board[row][col] = computer;
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    // Validate move
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ';
    }

    // Check win
    static boolean checkWin() {
        char p = isHumanTurn ? human : computer;

        // rows, cols, diagonals
        return (board[0][0] == p && board[0][1] == p && board[0][2] == p) ||
                (board[1][0] == p && board[1][1] == p && board[1][2] == p) ||
                (board[2][0] == p && board[2][1] == p && board[2][2] == p) ||
                (board[0][0] == p && board[1][0] == p && board[2][0] == p) ||
                (board[0][1] == p && board[1][1] == p && board[2][1] == p) ||
                (board[0][2] == p && board[1][2] == p && board[2][2] == p) ||
                (board[0][0] == p && board[1][1] == p && board[2][2] == p) ||
                (board[0][2] == p && board[1][1] == p && board[2][0] == p);
    }

    // Check draw
    static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }

    // Print board
    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("--|---|--");
        }
        System.out.println();
    }
}

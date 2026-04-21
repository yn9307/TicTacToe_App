package org.example;

public class TikTacToe_uc1 {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        initializeBoard();


        printBoard();

    }

    static void initializeBoard() {

        for (int row = 0; row < board.length; row++) {

            for (int col = 0; col < board[row].length; col++) {

                board[row][col] = '-';

            }

        }

    }

    static void printBoard() {

        for (int row = 0; row < board.length; row++) {

            for (int col = 0; col < board[row].length; col++) {

                System.out.print(board[row][col] + " ");

            }

            System.out.println();

        }

    }

}
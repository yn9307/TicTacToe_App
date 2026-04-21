package org.example;

 public class TikTacToe_uc5 {

    static char[][] board = {
            {'X', 'O', 'X'},
            {' ', ' ', 'O'},
            {'X', ' ', ' '}
    };

    public static void main(String[] args) {
        int row = 1;
        int col = 1;

        System.out.println(isValidMove(row, col));
    }

    // Check if move is valid
    static boolean isValidMove(int row, int col) {

        // Check bounds
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] == ' ') {
            return true;
        }

        return false;
    }
}
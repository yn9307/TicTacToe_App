package org.example;

public class TikTacToe_uc4 {
    public static void main(String[] args) {
        int slot = 5; // example

        System.out.println("Row: " + getRowFromSlot(slot));
        System.out.println("Column: " + getColFromSlot(slot));
    }

    // Convert slot (1–9) to row (0–2)
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    // Convert slot (1–9) to column (0–2)
    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }
}


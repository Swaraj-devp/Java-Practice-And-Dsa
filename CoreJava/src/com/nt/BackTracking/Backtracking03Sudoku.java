package com.nt.BackTracking;

public class Backtracking03Sudoku {

    public boolean helper(char[][] board, int row, int col) {
        if (row == board.length) {
            // Puzzle is solved when all rows are processed
            return true;
        }

        int nrow = 0;
        int ncol = 0;

        // Determine the next cell to process
        if (col != board.length - 1) {
            nrow = row;
            ncol = col + 1;
        } else {
            nrow = row + 1;
            ncol = 0;
        }

        if (board[row][col] != '.') {
            // Move to the next cell if the current cell is prefilled
            return helper(board, nrow, ncol);
        } else {
            for (int i = 1; i <= 9; i++) {
                if (isSafe(board, row, col, i)) {
                    board[row][col] = (char) (i + '0');  // Place number

                    if (helper(board, nrow, ncol)) {
                        return true;  // Return true if the puzzle is solved
                    }

                    // Undo the move (backtracking)
                    board[row][col] = '.';
                }
            }
        }
        return false;  // Return false if no valid number fits
    }

    public boolean isSafe(char[][] board, int row, int col, int number) {
        char numChar = (char) (number + '0');

        // Check if the number is present in the row or column
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] == numChar || board[row][i] == numChar) {
                return false;
            }
        }

        // Check if the number is present in the 3x3 subgrid
        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;
        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {
                if (board[i][j] == numChar) {
                    return false;
                }
            }
        }

        return true;  // Safe to place the number
    }

    public void solveSudoku(char[][] board) {
        helper(board, 0, 0);
    }

    // Helper method to check if the board is completely filled correctly
    public boolean isSolved(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == '.') {
                    return false; // Still contains empty cells
                }
            }
        }
        return true;
    }
}

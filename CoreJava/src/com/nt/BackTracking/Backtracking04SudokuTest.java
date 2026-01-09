package com.nt.BackTracking;

import org.junit.jupiter.api.Test;

class Backtracking04SudokuTest {

    @Test
    void testSolveSudoku() {
        Backtracking03Sudoku solver = new Backtracking03Sudoku();
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        solver.solveSudoku(board);
        assertTrue(solver.isSolved(board)); // Should solve successfully
    }

    @Test
    void testAlreadySolvedPuzzle() {
        Backtracking03Sudoku solver = new Backtracking03Sudoku();
        char[][] board = {
            {'5', '3', '4', '6', '7', '8', '9', '1', '2'},
            {'6', '7', '2', '1', '9', '5', '3', '4', '8'},
            {'1', '9', '8', '3', '4', '2', '5', '6', '7'},
            {'8', '5', '9', '7', '6', '1', '4', '2', '3'},
            {'4', '2', '6', '8', '5', '3', '7', '9', '1'},
            {'7', '1', '3', '9', '2', '4', '8', '5', '6'},
            {'9', '6', '1', '5', '3', '7', '2', '8', '4'},
            {'2', '8', '7', '4', '1', '9', '6', '3', '5'},
            {'3', '4', '5', '2', '8', '6', '1', '7', '9'}
        };
        solver.solveSudoku(board);
        assertTrue(solver.isSolved(board)); // Puzzle was already solved
    }

    @Test
    void testEmptyPuzzle() {
        Backtracking03Sudoku solver = new Backtracking03Sudoku();
        char[][] board = new char[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = '.';
            }
        }
        solver.solveSudoku(board);
        assertTrue(solver.isSolved(board)); // Should solve successfully
    }

    @Test
    void testComplexPuzzle() {
        Backtracking03Sudoku solver = new Backtracking03Sudoku();
        char[][] board = {
            {'.', '.', '5', '3', '.', '.', '.', '.', '.'},
            {'8', '.', '.', '.', '.', '.', '.', '2', '.'},
            {'.', '7', '.', '.', '1', '.', '5', '.', '.'},
            {'4', '.', '.', '.', '.', '5', '3', '.', '.'},
            {'.', '1', '.', '.', '7', '.', '.', '.', '6'},
            {'.', '.', '3', '2', '.', '.', '.', '8', '.'},
            {'.', '6', '.', '5', '.', '.', '.', '.', '9'},
            {'.', '.', '4', '.', '.', '.', '.', '3', '.'},
            {'.', '.', '.', '.', '.', '9', '7', '.', '.'}
        };
        solver.solveSudoku(board);
        assertTrue(solver.isSolved(board)); // Should solve successfully
    }

    @Test
    void testNoSolutionPuzzle() {
        Backtracking03Sudoku solver = new Backtracking03Sudoku();
        char[][] board = {
            {'5', '5', '.', '.', '7', '.', '.', '.', '.'}, // Invalid, duplicate '5' in the first row
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        solver.solveSudoku(board);
        assertFalse(solver.isSolved(board)); // Should not solve due to invalid setup
    }
}

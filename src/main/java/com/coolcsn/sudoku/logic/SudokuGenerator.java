package com.coolcsn.sudoku.logic;

import java.util.Random;

public class SudokuGenerator {

    private final Random rand = new Random();

    public int[][] generate() {
        int[][] board = new int[9][9];
        fill(board);
        removeNumbers(board, 40); // 40 removed = medium difficulty
        return board;
    }

    private boolean fill(int[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == 0) {
                    int[] nums = randomNumbers();
                    for (int n : nums) {
                        if (isValid(board, r, c, n)) {
                            board[r][c] = n;
                            if (fill(board)) return true;
                            board[r][c] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private int[] randomNumbers() {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
        return arr;
    }

    private boolean isValid(int[][] board, int r, int c, int num) {
        for (int i = 0; i < 9; i++) {
            if (board[r][i] == num) return false;
            if (board[i][c] == num) return false;
        }

        int startR = (r / 3) * 3;
        int startC = (c / 3) * 3;
        for (int rr = startR; rr < startR + 3; rr++) {
            for (int cc = startC; cc < startC + 3; cc++) {
                if (board[rr][cc] == num) return false;
            }
        }
        return true;
    }

    private void removeNumbers(int[][] board, int count) {
        while (count > 0) {
            int r = rand.nextInt(9);
            int c = rand.nextInt(9);
            if (board[r][c] != 0) {
                board[r][c] = 0;
                count--;
            }
        }
    }
}

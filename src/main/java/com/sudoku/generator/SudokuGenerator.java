package main.java.com.sudoku.generator;

import main.java.com.sudoku.filemanager.FileManager;

import java.util.*;

public class SudokuGenerator {
    private static final int SIZE = 9;
    // 空格数量对应简单、普通、困难
    private static final int[] difficultyLevels = {30, 40, 50};

    // 自动生成简单、普通、困难三种难度的数独问题各10题
    public static int[][] generateSudokus() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 10; j++) {
                int[][] board = new int[SIZE][SIZE];
                if (!generateFullSudoku(board)) {
                    return null;
                }
                removeNumbers(board, difficultyLevels[i]);
                FileManager.writeSudokuToFile("sudoku_" + (i == 0 ? "easy" : i == 1 ? "medium" : "hard") + "_" + j + ".txt", board);
                return board;
            }
        }
        return null;
    }

    private static boolean generateFullSudoku(int[][] board) {
        if (solveSudoku(board)) {
            return true;
        }
        return false;
    }

    private static boolean solveSudoku(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                //找到一个空单元格
                if (board[row][col] == 0) {
                    //尝试填入1到9
                    for (int num = 1; num <= 9; num++) {
                        // 检查是否合法
                        if (isValid(board, row, col, num)) {
                            // 填入数字
                            board[row][col] = num;
                            // 递归填充下一个单元格
                            if (solveSudoku(board)) {
                                // 如果成功，返回true
                                return true;
                            }
                            // 回溯，撤销当前填入的数字
                            board[row][col] = 0;
                        }
                    }
                    // 如果1到9都不合法，返回false
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isValid(int[][] board, int row, int col, int num) {
        for (int i = 0; i < SIZE; i++) {
            // 同一行或同一列有重复数字
            if (board[row][i] == num || board[i][col] == num) {
                return false;
            }
        }
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // 同一个3x3宫格有重复数字
                if (board[startRow + i][startCol + j] == num) {
                    return false;
                }
            }
        }
        // 当前数字合法
        return true;
    }

    // 移除一些数字，形成数独问题
    private static void removeNumbers(int[][] board, int count) {
        Random random = new Random();
        while (count > 0) {
            int row = random.nextInt(SIZE);
            int col = random.nextInt(SIZE);
            if (board[row][col] != 0) {
                board[row][col] = 0;
                count--;
            }
        }
    }
}
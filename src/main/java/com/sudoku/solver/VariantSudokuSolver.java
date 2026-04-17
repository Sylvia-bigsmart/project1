package main.java.com.sudoku.solver;

import main.java.com.sudoku.filemanager.FileManager;

import java.util.ArrayList;
import java.util.List;

public class VariantSudokuSolver {
    private static final int SIZE = 9;

    // 求解对角线数独问题
    public static void solveDiagonalSudoku(String inputFilePath, String outputFilePath) {
        int[][] board = FileManager.readSudokuFromFile(inputFilePath);
        List<int[][]> solutions = new ArrayList<>();
        solveDiagonalSudoku(board, solutions);
        for (int i = 0; i < solutions.size(); i++) {
            FileManager.writeSudokuToFile(outputFilePath + "_solution_" + i + ".txt", solutions.get(i));
        }
    }

    // 使用回溯法求解对角线数独问题
    private static boolean solveDiagonalSudoku(int[][] board, List<int[][]> solutions) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num <= 9; num++) {
                        if (isValid(board, row, col, num)) {
                            board[row][col] = num;
                            if (solveDiagonalSudoku(board, solutions)) {
                                solutions.add(cloneBoard(board));
                            }
                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    // 检查数字是否合法（包括对角线）
    private static boolean isValid(int[][] board, int row, int col, int num) {
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i] == num || board[i][col] == num) {
                return false;
            }
        }
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[startRow + i][startCol + j] == num) {
                    return false;
                }
            }
        }
        if (row == col || row + col == SIZE - 1) {
            for (int i = 0; i < SIZE; i++) {
                if (board[i][i] == num || board[i][SIZE - 1 - i] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    // 复制数独板
    private static int[][] cloneBoard(int[][] board) {
        int[][] clone = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(board[i], 0, clone[i], 0, SIZE);
        }
        return clone;
    }
}
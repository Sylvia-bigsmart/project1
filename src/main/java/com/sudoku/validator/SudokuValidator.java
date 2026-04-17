package main.java.com.sudoku.validator;

public class SudokuValidator {
    // 验证一个给定的解是否是数独的有效解
    public static boolean isValidSudoku(int[][] board) {
        for (int i = 0; i < 9; i++) {
            if (!isValidRow(board, i) || !isValidCol(board, i) || !isValidBox(board, i)) {
                return false;
            }
        }
        return true;
    }

    // 检查行是否有效
    private static boolean isValidRow(int[][] board, int row) {
        boolean[] seen = new boolean[10];
        for (int col = 0; col < 9; col++) {
            if (board[row][col] != 0 && seen[board[row][col]]) {
                return false;
            }
            seen[board[row][col]] = true;
        }
        return true;
    }

    // 检查列是否有效
    private static boolean isValidCol(int[][] board, int col) {
        boolean[] seen = new boolean[10];
        for (int row = 0; row < 9; row++) {
            if (board[row][col] != 0 && seen[board[row][col]]) {
                return false;
            }
            seen[board[row][col]] = true;
        }
        return true;
    }

    // 检查3x3宫格是否有效
    private static boolean isValidBox(int[][] board, int box) {
        boolean[] seen = new boolean[10];
        int startRow = (box / 3) * 3;
        int startCol = (box % 3) * 3;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                int num = board[startRow + row][startCol + col];
                if (num != 0 && seen[num]) {
                    return false;
                }
                seen[num] = true;
            }
        }
        return true;
    }
}
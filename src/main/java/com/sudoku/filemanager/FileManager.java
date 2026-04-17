package main.java.com.sudoku.filemanager;

import java.io.*;

public class FileManager {
    public static int[][] readSudokuFromFile(String filePath) {
        //创建一个9*9的新数组
        int[][] board = new int[9][9];
        //try catch补获异常
        //try-with-resources语法 声明和初始化资源并自动关闭
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int row = 0;
            while ((line = br.readLine()) != null) {
                //按空格分割每一行的内容
                String[] values = line.trim().split("\\s+");
                for (int col = 0; col < 9; col++) {
                    // 将字符串转换为整数并存储到数组中
                    board[row][col] = Integer.parseInt(values[col]);
                }
                row++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return board;
    }

    public static void writeSudokuToFile(String filePath, int[][] board) {
        //将一个二维数组（board）中的内容逐行写入到文件
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (int[] row : board) {
                for (int i = 0; i < 9; i++) {
                    bw.write(row[i] + (i == 8 ? "\n" : " "));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
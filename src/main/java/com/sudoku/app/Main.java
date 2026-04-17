package main.java.com.sudoku.app;

import main.java.com.sudoku.generator.SudokuGenerator;
import main.java.com.sudoku.gui.SudokuGUI;

import javax.swing.*;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        // 生成数独问题
        generateSudokus();

        // 启动图形化界面
        startGUI();
    }

    private static void generateSudokus() {
        // 自动生成简单、普通、困难三种难度的数独问题各10题
        SudokuGenerator.generateSudokus();
        //打印成功生成的消息
        System.out.println("Sudoku problems generated successfully!");
    }

    private static void startGUI() {
        // 启动图形化界面
        SwingUtilities.invokeLater(new Runnable() {
        //实现 Runnable 接口，重写 run 方法
            @Override
            public void run() {
        //在 run 方法中创建和显示 GUI
                new SudokuGUI().setVisible(true);
            }
        });
    }
}
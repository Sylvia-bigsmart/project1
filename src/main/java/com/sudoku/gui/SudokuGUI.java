package main.java.com.sudoku.gui;

import main.java.com.sudoku.solver.SudokuSolver;
import main.java.com.sudoku.validator.SudokuValidator;
import main.java.com.sudoku.generator.SudokuGenerator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class SudokuGUI extends JFrame {
    // 用于显示和输入数独问题的文本框数组
    private JTextField[][] cells;
    // 求解按钮
    private JButton solveButton;
    // 验证按钮
    private JButton validateButton;
    // 生成按钮
    private JButton generateButton;


    /**
     * 构造函数，初始化 GUI 组件
     */
    public SudokuGUI() {
        // 设置窗口标题
        setTitle("Sudoku Solver");
        // 设置窗口大小
        setSize(500, 500);
        // 设置默认关闭操作
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 设置布局管理器为边界布局
        setLayout(new BorderLayout());

        // 初始化 9x9 的文本框数组，用于输入和显示数独问题
        cells = new JTextField[9][9];
        // 创建一个 9x9 的网格布局面板
        JPanel gridPanel = new JPanel(new GridLayout(9, 9));
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                // 创建一个文本框
                cells[row][col] = new JTextField();
                // 设置文本居中对齐
                cells[row][col].setHorizontalAlignment(JTextField.CENTER);
                // 将文本框添加到网格面板
                gridPanel.add(cells[row][col]);
            }
        }
        // 将网格面板添加到窗口中心
        add(gridPanel, BorderLayout.CENTER);

        // 初始化按钮面板
        JPanel buttonPanel = new JPanel();
        // 求解按钮
        solveButton = new JButton("Solve");
        // 验证按钮
        validateButton = new JButton("Validate");
        // 生成按钮
        generateButton = new JButton("Generate");

        // 为按钮添加事件监听器
        solveButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // 调用求解方法
                        solveSudoku();
                    }
                });

        validateButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // 调用验证方法
                        validateSudoku();
                    }
                });

        generateButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // 调用生成方法
                        generateSudoku();
                    }
                });

        // 将按钮添加到按钮面板
        buttonPanel.add(solveButton);
        buttonPanel.add(validateButton);
        buttonPanel.add(generateButton);
        // 将按钮面板添加到窗口底部
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * 求解数独问题
     */
    private void solveSudoku() {
        // 从文本框获取数独问题
        int[][] board = getBoardFromCells();
        // 用于存储解的列表
        List<int[][]> solutions = new ArrayList<>();
        // 调用求解方法
        SudokuSolver.solveSudokus(board, solutions);
        // 显示第一个解
        if (!solutions.isEmpty()) {
            setCellsFromBoard(solutions.get(0));
        } else {
            // 显示无解提示
            JOptionPane.showMessageDialog(this, "No solution found!");
        }
    }


    /**
     * 验证数独解的有效性
     */
    private void validateSudoku() {
        // 从文本框获取数独问题
        int[][] board = getBoardFromCells();
        // 调用验证方法
        if (SudokuValidator.isValidSudoku(board)) {
            // 显示有效提示
            JOptionPane.showMessageDialog(this, "Valid solution!");
        } else {
            // 显示无效提示
            JOptionPane.showMessageDialog(this, "Invalid solution!");
        }
    }


    /**
     * 生成数独问题
     */
    private void generateSudoku() {
        try {
            // 调用生成方法
            int[][] board = SudokuGenerator.generateSudokus();
            // 将生成的数独问题显示在文本框中
            setCellsFromBoard(board);
        } catch (Exception e) {
            e.printStackTrace();
            // 显示生成错误提示
            JOptionPane.showMessageDialog(this, "Error generating Sudoku: " + e.getMessage());
        }
    }

    /**
     * 从文本框获取数独问题
     */
    private int[][] getBoardFromCells() {
        // 创建一个 9x9 的二维数组
        int[][] board = new int[9][9];
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                // 获取文本框的内容
                String text = cells[row][col].getText();
                // 将内容转换为整数，空字符串转换为0
                board[row][col] = text.isEmpty() ? 0 : Integer.parseInt(text);
            }
        }
        return board;
    }

    /**
     * 将数独问题显示在文本框中
     */
    private void setCellsFromBoard(int[][] board) {
        if (board == null) {
            JOptionPane.showMessageDialog(this, "Generated board is null!");
            return;
        }
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == 0) {
                    cells[row][col].setText("");
                } else {
                    // 将数独问题显示在文本框中
                    cells[row][col].setText(String.valueOf(board[row][col]));
                }
            }
        }
    }


    /**
     * 主方法，启动 GUI
     */
    public static void main(String[] args) {
        // 使用 SwingUtilities.invokeLater 确保 GUI 在事件分发线程中创建
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            // 创建并显示 GUI
            public void run() {
                new SudokuGUI().setVisible(true);
            }
        });
    }
}
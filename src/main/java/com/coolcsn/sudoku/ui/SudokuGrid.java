package com.coolcsn.sudoku.ui;

import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class SudokuGrid extends GridPane {

    private final TextField[][] cells = new TextField[9][9];

    public SudokuGrid() {
        setHgap(2);
        setVgap(2);

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                TextField tf = new TextField();
                tf.setPrefSize(50, 50);
                tf.setAlignment(Pos.CENTER);
                tf.setStyle("-fx-font-size: 20; -fx-border-color: black;");

                cells[r][c] = tf;
                add(tf, c, r);
            }
        }
    }

    public void setBoard(int[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                cells[r][c].setText(board[r][c] == 0 ? "" : String.valueOf(board[r][c]));
            }
        }
    }
}

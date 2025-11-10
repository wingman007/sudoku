package com.coolcsn.sudoku;

import com.coolcsn.sudoku.logic.SudokuGenerator;
import com.coolcsn.sudoku.ui.SudokuGrid;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class SudokuApp extends Application {

    @Override
    public void start(Stage stage) {
        SudokuGrid grid = new SudokuGrid();
        SudokuGenerator generator = new SudokuGenerator();

        Button generateButton = new Button("Generate Sudoku");
        generateButton.setOnAction(e -> {
            int[][] board = generator.generate();
            grid.setBoard(board);
        });

        BorderPane root = new BorderPane();
        root.setTop(generateButton);
        root.setCenter(grid);

        Scene scene = new Scene(root, 600, 650);
        stage.setTitle("Sudoku Generator");
        stage.setScene(scene);
        stage.show();

        generateButton.fire();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

package academy.solvers.toolstosolve;

import academy.maze.dto.Maze;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CreatingMazeFromFile {
    public static Maze createMaze(String nameOfFile) {
        int numberOfRows = 0;
        int numberOfCols = 0;

        try(BufferedReader reader = new BufferedReader(new FileReader(nameOfFile)))
        {
            String s;
            while((s = reader.readLine()) != null) {
                if(numberOfRows == 0) {
                    numberOfCols = s.codePointCount(0, s.length());
                }
                numberOfRows++;
            }
        } catch (IOException e) { return null; }

        int rows = (int)(0.5 * (numberOfRows - 1));
        int cols = (int)(0.5 * (numberOfCols - 1));
        int totalNumber = rows * cols;
        int[][] matrix = new int[totalNumber][totalNumber];

        try(BufferedReader reader = new BufferedReader(new FileReader((nameOfFile))))
        {
            String line;
            int rowsOfCoreMatrix = 0;
            int counter = 0;
            while ((line = reader.readLine()) != null) {
                int[] symbols = line.codePoints().toArray();
                if(counter == 0 || counter == numberOfRows - 1) {
                    counter++;
                    continue;
                }

                if(counter % 2 == 1) {
                    for(int i = 2, counterInLine = 0; i < numberOfCols; i += 2, counterInLine++) {
                        char symbol = (char) symbols[i];
                        if(symbol == ' ' || symbol == '　') {
                            int index = rowsOfCoreMatrix * cols + counterInLine;
                            matrix[index][index + 1] = 1;
                            matrix[index + 1][index] = 1;
                        }
                    }

                } else {
                    for(int i = 1, counterInLine = 0; i < numberOfCols; i += 2, counterInLine++) {
                        char symbol = (char) symbols[i];
                        if(symbol == ' ' || symbol == '　') {
                            int index = rowsOfCoreMatrix * cols + counterInLine;
                            matrix[index][index + cols] = 1;
                            matrix[index + cols][index] = 1;
                        }
                    }

                    rowsOfCoreMatrix++;
                }

                counter++;
            }
        } catch (IOException e) { return null; }

        return new Maze(matrix, rows, cols);
    }
}

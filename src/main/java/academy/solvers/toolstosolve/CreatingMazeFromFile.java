package academy.solvers.toolstosolve;

import academy.tools.entites.dto.Maze;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Парсит файл, чтобы создать матрицу смежности лабиринта содержащегося в файле
 * определяет с какими поверхностями работает и есть ли в них преграды и бустеры
 */
public class CreatingMazeFromFile {
    private static final int CONSTRUCTION_SIGN = 0x1F6A7;
    private static final int COIN = 0x1FA99;
    private static final int SPACE = 0x3000;
    public static boolean withAdditionalElement;
    public static Maze createMaze(String nameOfFile) {
        int numberOfRows = 0;
        int numberOfCols = 0;

        withAdditionalElement = false;

        try(BufferedReader reader = new BufferedReader(new FileReader(nameOfFile)))
        {
            String s;
            while((s = reader.readLine()) != null) {
                if(numberOfRows == 0) {
                    numberOfCols = s.codePointCount(0, s.length());
                }
                int[] symbols = s.codePoints().toArray();
                for(int i = 0; i < symbols.length; i++) {
                    int symbol = symbols[i];
                    if(symbol == '*' || symbol == '%' ||
                        symbol == CONSTRUCTION_SIGN ||
                        symbol == COIN) {
                        withAdditionalElement = true;
                    }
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
                        int symbol = symbols[i];
                        int index = rowsOfCoreMatrix * cols + counterInLine;
                        chooseTypeOfEdge(symbol, withAdditionalElement, matrix, index, 1);
                    }

                } else {
                    for(int i = 1, counterInLine = 0; i < numberOfCols; i += 2, counterInLine++) {

                        int symbol = symbols[i];
                        int index = rowsOfCoreMatrix * cols + counterInLine;
                        chooseTypeOfEdge(symbol, withAdditionalElement, matrix, index, cols);
                    }

                    rowsOfCoreMatrix++;
                }

                counter++;
            }
        } catch (IOException e) { return null; }

        return new Maze(matrix, rows, cols);
    }

    private static void chooseTypeOfEdge(int symbol, boolean withAdditionalElement,
                                         int[][] matrix, int index, int shift) {
        if(symbol == SPACE && withAdditionalElement) {
            matrix[index][index + shift] = 5;
            matrix[index + shift][index] = 5;
        } else if (symbol == SPACE ) {
            matrix[index][index + shift] = 1;
            matrix[index + shift][index] = 1;
        } else if(symbol == ' ') {
            matrix[index][index + shift] = 1;
            matrix[index + shift][index] = 1;
        } else if(symbol == '*' || symbol == COIN) {
            matrix[index][index + shift] = 3;
            matrix[index + shift][index] = 3;
        } else if(symbol == '%' || symbol == CONSTRUCTION_SIGN) {
            matrix[index][index + shift] = 7;
            matrix[index + shift][index] = 7;
        }
    }
}
























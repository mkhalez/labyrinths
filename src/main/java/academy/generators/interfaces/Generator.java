package academy.generators.interfaces;

import academy.tools.entites.dto.Maze;

/** Генератор лабиринта createGridMatrix создает матрицу смежности grid-решетки */
public interface Generator {
    Maze generate();

    default void createGridMatrix(int totalNumber, int cols, int rows, int[][] matrix) {
        for (int i = 0; i < totalNumber; i++) {
            int currentRow = i / cols;
            int currentCol = i % cols;

            // верхняя связь
            if (currentRow > 0) matrix[i][i - cols] = 1;

            // нижняя связь
            if (currentRow < rows - 1) matrix[i][i + cols] = 1;

            // связь справа
            if (currentCol > 0) matrix[i][i - 1] = 1;

            // связь слева
            if (currentCol < cols - 1) matrix[i][i + 1] = 1;
        }
    }
}

package academy.generators.toolstodisplay.enteties;

import academy.tools.entites.dto.Maze;
import academy.tools.entites.makers.MazeStringBuilder;

/** Создает строку для последующего вывода в консоль или записи в файл */
public class CreatingStringFromMaze {
    public static String create(Maze maze, String surface, String space, String booster, String barrier) {
        int rows = maze.initialRows();
        int cols = maze.initialCols();

        return MazeStringBuilder.buildMazeString(
                maze,
                rows,
                cols,
                (index, sb) -> sb.append(space), // логика для ячейки
                (upperIndex, sb) -> {
                    int response = maze.adjacencyMatrix()[upperIndex][upperIndex + cols];
                    switch (response) {
                        case 0 -> sb.append(surface);
                        case 1, 5 -> sb.append(space);
                        case 3 -> sb.append(booster);
                        case 7 -> sb.append(barrier);
                        default -> sb.append(space);
                    }
                },
                surface);
    }
}

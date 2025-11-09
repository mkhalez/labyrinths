package academy.generators.toolstodisplay.enteties;

import academy.tools.entites.dto.Maze;

/** Создает строку для последующего вывода в консоль или записи в файл */
public class CreatingStringFromMaze {
    public static String create(Maze maze, String surface, String space, String booster, String barrier) {
        int rows = maze.initialRows();
        int cols = maze.initialCols();
        StringBuilder result = new StringBuilder(surface.repeat(cols * 2 + 1) + "\n");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (j == 0) result.append(surface);
                result.append(space);
                if (j == cols - 1) {
                    result.append(surface).append("\n");

                    if (i == rows - 1) {
                        result.append(surface.repeat(cols * 2 + 1)).append("\n");
                        continue;
                    }
                    ;

                    result.append(surface);

                    for (int k = 0, indexOfCellToCompare = 0; k < cols * 2 - 1; k++) {
                        if ((k & 1) == 1) {
                            result.append(surface);
                            continue;
                        }
                        int upperIndexInMatrix = i * cols + indexOfCellToCompare;
                        int lowerIndexInMatrix = (i + 1) * cols + indexOfCellToCompare;
                        chooseTypeOfSurface(
                                maze.adjacencyMatrix()[upperIndexInMatrix][lowerIndexInMatrix],
                                result,
                                surface,
                                space,
                                booster,
                                barrier);

                        indexOfCellToCompare++;
                    }
                    result.append(surface).append("\n");

                    continue;
                }

                chooseTypeOfSurface(
                        maze.adjacencyMatrix()[i * cols + j][i * cols + j + 1],
                        result,
                        surface,
                        space,
                        booster,
                        barrier);
            }
        }
        return result.toString();
    }

    private static void chooseTypeOfSurface(
            int response, StringBuilder result, String surface, String space, String booster, String barrier) {
        switch (response) {
            case 0:
                result.append(surface);
                break;

            case 1:
            case 5:
                result.append(space);
                break;

            case 3:
                result.append(booster);
                break;

            case 7:
                result.append(barrier);
                break;
            default:
                result.append(space);

        }
    }
}

package academy.solvers.toolstodispaly.entites;

import academy.tools.entites.dto.Edge;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;

/** Создает строку по матрице смежности решенного лабиринта с путем */
public class CreatingStringFromMazeWithPath {
    public static String create(
            Maze maze,
            PathInMaze path,
            String surface,
            String space,
            String startPoint,
            String endPoint,
            String symbolOfPath) {
        int rows = maze.initialRows();
        int cols = maze.initialCols();
        int numberOfStart = path.vertexOfStart();
        int finishVertex = path.vertexOfEnd();
        StringBuilder result = new StringBuilder(surface.repeat(cols * 2 + 1) + "\n");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (j == 0) result.append(surface);
                if (i * cols + j == numberOfStart) {
                    result.append(startPoint);
                } else if (i * cols + j == finishVertex) {
                    result.append(endPoint);
                } else if (path.containsInVertexes(i * cols + j)) {
                    result.append(symbolOfPath);
                } else {
                    result.append(space);
                }
                if (j == cols - 1) {
                    result.append(surface).append("\n");

                    if (i == rows - 1) {
                        result.append(surface.repeat(cols * 2 + 1)).append("\n");
                        continue;
                    }

                    result.append(surface);

                    for (int k = 0, indexOfCellToCompare = 0; k < cols * 2 - 1; k++) {
                        if ((k & 1) == 1) {
                            result.append(surface);
                            continue;
                        }
                        int upperIndexInMatrix = i * cols + indexOfCellToCompare;
                        int lowerIndexInMatrix = (i + 1) * cols + indexOfCellToCompare;
                        if (maze.adjacencyMatrix()[upperIndexInMatrix][lowerIndexInMatrix] == 0) {
                            result.append(surface);
                        } else {
                            if (path.containsInEdges(new Edge(upperIndexInMatrix, lowerIndexInMatrix))) {
                                result.append(symbolOfPath);
                            } else {
                                result.append(space);
                            }
                        }
                        indexOfCellToCompare++;
                    }
                    result.append(surface).append("\n");

                    continue;
                }
                int first = i * cols + j;
                int second = i * cols + j + 1;
                boolean isPath = path.containsInEdges(new Edge(first, second));
                int response = maze.adjacencyMatrix()[first][second];
                if (isPath) response = 2;
                switch (response) {
                    case 0:
                        result.append(surface);
                        break;

                    case 1:
                    case 3:
                    case 5:
                    case 7:
                        result.append(space);
                        break;
                    case 2:
                        result.append(symbolOfPath);
                    default:
                        result.append(space);

                }
            }
        }
        return result.toString();
    }
}

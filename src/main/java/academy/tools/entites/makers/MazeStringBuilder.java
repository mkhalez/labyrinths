package academy.tools.entites.makers;

import academy.tools.entites.dto.Edge;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;

public class MazeStringBuilder {

    public static String create(
            Maze maze,
            PathInMaze path,
            String surface,
            String space,
            String startPoint,
            String endPoint,
            String symbolOfPath,
            String booster,
            String barrier) {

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
                        indexOfCellToCompare++;

                        int responce = maze.adjacencyMatrix()[upperIndexInMatrix][lowerIndexInMatrix];
                        if (path.containsInEdges(new Edge(upperIndexInMatrix, lowerIndexInMatrix))) {
                            result.append(symbolOfPath);

                        } else {
                            check(responce, result, surface, space, booster, symbolOfPath, barrier);
                        }
                    }
                    result.append(surface).append("\n");

                    continue;
                }
                int first = i * cols + j;
                int second = i * cols + j + 1;
                boolean isPath = path.containsInEdges(new Edge(first, second));
                if (isPath) {
                    result.append(symbolOfPath);
                    continue;
                }
                check(maze.adjacencyMatrix()[first][second], result, surface, space, booster, symbolOfPath, barrier);
            }
        }
        return result.toString();
    }

    private static void check(
            int response,
            StringBuilder result,
            String surface,
            String space,
            String booster,
            String symbolOfPath,
            String barrier) {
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

            case 2:
                result.append(symbolOfPath);
                break;
            case 7:
                result.append(barrier);
                break;
            default:
                result.append(space);
        }
    }
}

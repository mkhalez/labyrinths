package academy.solvers.toolstodispaly.entites;

import academy.tools.entites.dto.Edge;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.makers.MazeStringBuilder;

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
        int start = path.vertexOfStart();
        int end = path.vertexOfEnd();

        return MazeStringBuilder.buildMazeString(
                maze,
                rows,
                cols,
                (index, sb) -> {
                    if (index == start) sb.append(startPoint);
                    else if (index == end) sb.append(endPoint);
                    else if (path.containsInVertexes(index)) sb.append(symbolOfPath);
                    else sb.append(space);
                },
                (upperIndex, sb) -> {
                    int lowerIndex = upperIndex + cols;
                    if (maze.adjacencyMatrix()[upperIndex][lowerIndex] == 0) sb.append(surface);
                    else if (path.containsInEdges(new Edge(upperIndex, lowerIndex))) sb.append(symbolOfPath);
                    else sb.append(space);
                },
                surface);
    }
}

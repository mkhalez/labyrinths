package academy.solvers.toolstosolve;

import academy.solvers.interfaces.Solver;
import academy.tools.entites.dto.Edge;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.dto.Point;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Решает лабиринт алгоритмом A* это модифицированный алгоритм дейкстры в котором для вычисления какую вершину
 * обрабатывать берется не только расстояние до стартовой точки, но и рассчитывается примерное расстояние до конечной и
 * выбирается минимальное. Дополнительно в отличие от дейкстры алгоритм останавливает работу не только, когда вершины
 * обработаны, но и когда нужная вершина достигнута и вес этой вершины меньше, чем у всех остальных вершин. В остальном
 * реализация точь-в-точь как у дейкстры. Для расчета приблизительного расстояния от данной вершины до конечной
 * используется манхетансоке расстояние Ознакомиться с описанием алгоритма можно по ссылке <a
 * href="https://ru.wikipedia.org/wiki/A">...</a>*
 */
public class SolverByAStar implements Solver {
    private final int[][] matrix;
    private final int rows;
    private final int cols;
    private final int totalNumber;
    private static final int INFINITY = 10000;

    public SolverByAStar(int[][] matrix, int rows, int cols) {
        this.matrix = matrix;
        this.rows = rows;
        this.cols = cols;
        totalNumber = rows * cols;
    }

    @Override
    public PathInMaze solve(Point start, Point end) {
        int numberOfStart = start.x() * cols + start.y();
        int finishVertex = end.x() * cols + end.y();
        int[] path = new int[totalNumber];
        Vertex[] vertexes = new Vertex[totalNumber];

        for (int i = 0; i < vertexes.length; i++) {
            vertexes[i] = new Vertex(false, INFINITY);
        }

        vertexes[numberOfStart].count = 0;
        Arrays.fill(path, numberOfStart);

        while (true) {
            int indexOfMinNotPassed = -1;
            int minValue = INFINITY;
            for (int i = 0; i < vertexes.length; i++) {
                int currentValue = vertexes[i].count
                        + manhattanDistance((int) (i / cols), (int) (i % cols), (int) (finishVertex / cols), (int)
                                (finishVertex % cols));
                if (!vertexes[i].passed && currentValue < minValue) {
                    indexOfMinNotPassed = i;
                    minValue = currentValue;
                }
            }

            if (indexOfMinNotPassed == -1) break;

            for (int i = 0; i < totalNumber; i++) {
                int value = matrix[indexOfMinNotPassed][i];
                if (value != 0
                        && !vertexes[i].passed
                        && vertexes[indexOfMinNotPassed].count + value < vertexes[i].count) {
                    vertexes[i].count = vertexes[indexOfMinNotPassed].count + value;
                    path[i] = indexOfMinNotPassed;
                }
            }
            vertexes[indexOfMinNotPassed].passed = true;
            if (vertexes[finishVertex].passed) {
                boolean isSmallerValue = true;
                for (Vertex vertex : vertexes) {
                    if (vertex.count < vertexes[finishVertex].count) isSmallerValue = false;
                }
                if (isSmallerValue) break;
            }
        }

        List<Integer> pathToFinishVertex = new ArrayList<>();
        int current = finishVertex;
        while (current != numberOfStart) {
            pathToFinishVertex.addFirst(current);
            current = path[current];
        }
        pathToFinishVertex.addFirst(numberOfStart);

        Set<Edge> edges = new HashSet<>();
        for (int i = 1; i < pathToFinishVertex.size(); i++) {
            edges.add(new Edge(pathToFinishVertex.get(i - 1), pathToFinishVertex.get(i)));
        }

        return new PathInMaze(edges, pathToFinishVertex, numberOfStart, finishVertex);
    }

    private int manhattanDistance(int currentX, int currentY, int finishX, int finishY) {
        return Math.abs(currentX - finishX) + Math.abs(currentY - finishY);
    }
}

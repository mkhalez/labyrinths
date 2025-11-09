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
 * Алгоритм решения лабиринта с помощью дейкстры. Суть алгоритма: Куча хранит вершины, в которых есть поле, обработана
 * ли вершина или нет, и вес ее(сумма взвешенных ребер, по которым обеспечивается кратчайший путь до нее либо
 * бесконечность). Сперва все вершины не обработаны и веса у них бесконечность. Затем выбирается стартовая вершина и вес
 * ее становиться 0. Core часть алгоритма: Мы выбираем необработанную вершину с минимальным весом, пока это возможно, и
 * пересчитываем все вершины с которыми она связана, если сумма веса данной вершины плюс сумма ребра связывающего
 * обрабатываемую вершину и выбранную меньше чем, вес выбранной вершины, то мы изменяем вес этой выбранной вершины на
 * полученную сумму. Повторяем core часть. Ознакомиться с описанием алгоритма <a
 * href="https://habr.com/ru/articles/111361/">...</a>
 */
public class SolverByDijkstra implements Solver {
    private final int[][] matrix;
    private final int rows;
    private final int cols;
    private final int totalNumber;
    private static final int INFINITY = 10000;

    public SolverByDijkstra(int[][] matrix, int rows, int cols) {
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
                if (!vertexes[i].passed && vertexes[i].count < minValue) {
                    indexOfMinNotPassed = i;
                    minValue = vertexes[i].count;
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
        }

        List<Integer> pathOfFinishVertex = new ArrayList<>();
        int current = finishVertex;
        while (current != numberOfStart) {
            pathOfFinishVertex.addFirst(current);
            current = path[current];
        }
        pathOfFinishVertex.addFirst(numberOfStart);

        Set<Edge> edges = new HashSet<>();
        for (int i = 1; i < pathOfFinishVertex.size(); i++) {
            edges.add(new Edge(pathOfFinishVertex.get(i - 1), pathOfFinishVertex.get(i)));
        }

        return new PathInMaze(edges, pathOfFinishVertex, numberOfStart, finishVertex);
    }
}

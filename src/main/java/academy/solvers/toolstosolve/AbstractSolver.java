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

public abstract class AbstractSolver implements Solver {
    protected final int[][] matrix;
    protected final int cols;
    protected final int totalNumber;
    protected static final int INFINITY = 100000;

    public AbstractSolver(int[][] matrix, int rows, int cols) {
        this.matrix = matrix;
        this.cols = cols;
        this.totalNumber = rows * cols;
    }

    @Override
    public PathInMaze solve(Point start, Point end) {
        int startIdx = start.x() * cols + start.y();
        int endIdx = end.x() * cols + end.y();
        int[] path = new int[totalNumber];
        Vertex[] vertexes = new Vertex[totalNumber];
        for (int i = 0; i < vertexes.length; i++) vertexes[i] = new Vertex(false, INFINITY);
        vertexes[startIdx].count = 0;
        Arrays.fill(path, startIdx);

        while (true) {
            int indexOfMin = -1;
            int minValue = INFINITY;
            for (int i = 0; i < vertexes.length; i++) {
                int value = evaluateVertex(i, vertexes, endIdx);
                if (!vertexes[i].passed && value < minValue) {
                    indexOfMin = i;
                    minValue = value;
                }
            }
            if (indexOfMin == -1) break;

            for (int i = 0; i < totalNumber; i++) {
                int weight = matrix[indexOfMin][i];
                if (weight != 0 && !vertexes[i].passed && vertexes[indexOfMin].count + weight < vertexes[i].count) {
                    vertexes[i].count = vertexes[indexOfMin].count + weight;
                    path[i] = indexOfMin;
                }
            }
            vertexes[indexOfMin].passed = true;
            if (endCondition(vertexes, endIdx)) break;
        }

        List<Integer> pathToEnd = new ArrayList<>();
        int current = endIdx;
        while (current != startIdx) {
            pathToEnd.add(0, current);
            current = path[current];
        }
        pathToEnd.add(0, startIdx);

        Set<Edge> edges = new HashSet<>();
        for (int i = 1; i < pathToEnd.size(); i++) {
            edges.add(new Edge(pathToEnd.get(i - 1), pathToEnd.get(i)));
        }

        return new PathInMaze(edges, pathToEnd, startIdx, endIdx);
    }

    protected abstract int evaluateVertex(int index, Vertex[] vertexes, int endIdx);

    protected boolean endCondition(Vertex[] vertexes, int endIdx) {
        return false;
    }
}

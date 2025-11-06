package academy.generators.algoforgenerate;

import academy.generators.algoforgenerate.toolstogenerate.Edge;
import academy.generators.interfaces.Generator;
import academy.maze.dto.Maze;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.Stack;

public class GeneratorByDFS implements Generator {
    private final int[][] matrix;
    private final int rows;
    private final int cols;
    private final int totalNumber;

    public GeneratorByDFS(int height, int width) {
        rows = height;
        cols = width;
        totalNumber = cols * rows;
        matrix = new int[totalNumber][totalNumber];
    }

    @Override
    public Maze generate() {
        Set<Integer> passedVertex = new HashSet<>();
        Stack<Integer> flowOfVertex = new Stack<>();
        Set<Edge> usingInPathEdges = new HashSet<>();
        createGridMatrix(totalNumber, cols, rows, matrix);

        Random random = new Random();
        int randomVertex = random.nextInt(totalNumber);
        flowOfVertex.push(randomVertex);
        passedVertex.add(randomVertex);

        while(!flowOfVertex.isEmpty()) {
            int currentVertex = flowOfVertex.pop();
            List<Integer> edges = new ArrayList<>();
            for(int i = 0; i < totalNumber; i++) {
                if(matrix[currentVertex][i] == 1 && !usingInPathEdges.contains(new Edge(i, currentVertex))) {
                    if(passedVertex.contains(i)) {
                        matrix[currentVertex][i] = 0;
                        matrix[i][currentVertex] = 0;
                    } else{
                        edges.add(i);
                    }

                }
            }
            if(!edges.isEmpty()) {
                flowOfVertex.push(currentVertex);
                int index = random.nextInt(edges.size());
                int randomEdge = edges.get(index);
                usingInPathEdges.add(new Edge(randomEdge, currentVertex));
                passedVertex.add(randomEdge);
                flowOfVertex.push(randomEdge);
            }
        }
        return new Maze(matrix, rows, cols);
    }
}

package academy.generators.algoforgenerate;

import academy.generators.algoforgenerate.toolstogenerate.Edge;
import academy.generators.interfaces.Generator;
import academy.maze.dto.Maze;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

public class GeneratorByPrim implements Generator {
    private final int[][] matrix;
    private final int rows;
    private final int cols;
    private final int totalNumber;


    public GeneratorByPrim(int height, int width) {
        rows = height;
        cols = width;
        totalNumber = cols * rows;
        matrix = new int[totalNumber][totalNumber];
    }

    @Override
    public Maze generate() {
        Set<Integer> passedVertex = new HashSet<>();
        Set<Edge> edges = new HashSet<>();

        createGridMatrix(totalNumber, cols, rows, matrix);

        Random random = new Random();

        int randomVertex = random.nextInt(totalNumber);
        passedVertex.add(randomVertex);

        for(int i = 0; i < totalNumber; i++) {
            if(matrix[randomVertex][i] == 1) edges.add(new Edge(randomVertex, i));
        }

        while(!edges.isEmpty()) {
            List<Edge> listEdges = new ArrayList<>(edges);
            int indexOfEdges = random.nextInt(listEdges.size());
            Edge currentEdge = listEdges.get(indexOfEdges);

            int firstVertex = currentEdge.oneVertex();
            int secondVertex = currentEdge.twoVertex();
            if(passedVertex.contains(firstVertex) && passedVertex.contains(secondVertex)) {

                matrix[firstVertex][secondVertex] = 0;
                matrix[secondVertex][firstVertex] = 0;
                edges.remove(currentEdge);
                continue;
            }

            if(!passedVertex.contains(secondVertex)) {
                passedVertex.add(secondVertex);
                for(int i = 0; i < totalNumber; i++) {
                    if(matrix[secondVertex][i] == 1) edges.add(new Edge(secondVertex, i));
                }
            }
            else {
                passedVertex.add(firstVertex);
                for(int i = 0; i < totalNumber; i++) {
                    if(matrix[firstVertex][i] == 1) edges.add(new Edge(firstVertex, i));
                }
            }

            edges.remove(currentEdge);
        }

        return new Maze(matrix, rows, cols);
    }
}

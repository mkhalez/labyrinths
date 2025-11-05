package academy.generators.algoforgenerate;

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
    Set<Integer> passedVertex = new HashSet<>();
    Set<Edge> edges = new HashSet<>();

    private static class Edge {
        int oneVertex;
        int twoVertex;

        public Edge(int oneVertex, int twoVertex) {
            this.oneVertex = oneVertex;
            this.twoVertex = twoVertex;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) return true;
            if (object == null || getClass() != object.getClass()) return false;
            Edge edge = (Edge)object;
            if(edge.oneVertex == this.oneVertex && edge.twoVertex == this.twoVertex) return true;
            return edge.twoVertex == this.oneVertex && edge.oneVertex == this.twoVertex;
        }

        @Override
        public int hashCode() {
            int v1 = Math.min(oneVertex, twoVertex);
            int v2 = Math.max(oneVertex, twoVertex);
            return Objects.hash(v1, v2);
        }

    }

    public GeneratorByPrim(int height, int width) {
        rows = height;
        cols = width;
        totalNumber = cols * rows;
        matrix = new int[totalNumber][totalNumber];

    }

    @Override
    public Maze generate() {
        createGridMatrix();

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

            int firstVertex = currentEdge.oneVertex;
            int secondVertex = currentEdge.twoVertex;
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

        return new Maze(matrix);
    }

    public void createGridMatrix() {
        for(int i = 0; i < totalNumber; i++) {
            int currentRow = i / cols;
            int currentCol = i % cols;

            //верхняя связь
            if(currentRow > 0) matrix[i][i - cols] = 1;

            // нижняя связь
            if(currentRow < rows - 1) matrix[i][i + cols] = 1;

            // связь справа
            if(currentCol > 0) matrix[i][i-1] = 1;

            // связь слева
            if(currentCol < cols - 1) matrix[i][i+1] = 1;
        }
    }
}

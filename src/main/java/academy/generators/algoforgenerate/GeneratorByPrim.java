package academy.generators.algoforgenerate;

import academy.generators.interfaces.Generator;
import academy.tools.entites.dto.Edge;
import academy.tools.entites.dto.Maze;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * * Алгоритм создает матрицу смежности grid решетки используя алгоритм Прима, по поиску остовного дерева, модификация
 * классического алгоритма заключается в том, что мы выбираем, не минимальное по стоимости ребро, а произвольное, что
 * логично ведь все ребра-соседи находятся на одинаковом расстоянии. Суть алгоритма начальный выбор вершины, запись в
 * кучу ее ребер и отметкой, что эта вершина пройдена. Затем алгоритм каждый раз выбирает произвольное ребро из кучи.
 * Затем идет условие, что если ребро содержит две вершины в которых мы были, то между этими вершинами в матрице
 * смежности ребро удаляется, в случае, если одна вершина не посещена, то она отмечается как посещенная и в кучу
 * добавляются все ее ребра. Алгоритм продолжается пока в куче есть ребра. С классическим алгоритмом Прима можно
 * ознакомиться в статье <a href="https://habr.com/ru/articles/569444/">...</a>
 */
public class GeneratorByPrim implements Generator {
    private final int[][] matrix;
    private final int rows;
    private final int cols;
    private final int totalNumber;
    private final Random random = new Random();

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

        int randomVertex = random.nextInt(totalNumber);
        passedVertex.add(randomVertex);

        for (int i = 0; i < totalNumber; i++) {
            if (matrix[randomVertex][i] == 1) edges.add(new Edge(randomVertex, i));
        }

        while (!edges.isEmpty()) {
            List<Edge> listEdges = new ArrayList<>(edges);
            int indexOfEdges = random.nextInt(listEdges.size());
            Edge currentEdge = listEdges.get(indexOfEdges);

            int firstVertex = currentEdge.oneVertex();
            int secondVertex = currentEdge.twoVertex();
            if (passedVertex.contains(firstVertex) && passedVertex.contains(secondVertex)) {

                matrix[firstVertex][secondVertex] = 0;
                matrix[secondVertex][firstVertex] = 0;
                edges.remove(currentEdge);
                continue;
            }

            if (!passedVertex.contains(secondVertex)) {
                passedVertex.add(secondVertex);
                for (int i = 0; i < totalNumber; i++) {
                    if (matrix[secondVertex][i] == 1) edges.add(new Edge(secondVertex, i));
                }
            } else {
                passedVertex.add(firstVertex);
                for (int i = 0; i < totalNumber; i++) {
                    if (matrix[firstVertex][i] == 1) edges.add(new Edge(firstVertex, i));
                }
            }

            edges.remove(currentEdge);
        }

        return new Maze(matrix, rows, cols);
    }
}

package academy.generators.algoforgenerate;

import academy.generators.interfaces.Generator;
import academy.tools.entites.dto.Edge;
import academy.tools.entites.dto.Maze;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.Stack;

/**
 * Класс реализует алгоритм построения лабиринта на базе DFS Алгоритм: Сначала создается матрица смежности grid-решетки
 * В стеке храниться очередь обработки вершин, в passedVertex пройденные вершины и в usingInPathEdges сущность ребро,
 * которая хранит две вершины На каждом этапе из стека достаем вершину и смотрим по матрице смежности. Если данная
 * вершина в grid-решетки связана с какой-то вершиной_i, но в этой вершине_i мы уже были, то ставим стенку, то есть
 * значение 0 в матрице смежности, иначе добавляем в список ребер-претендентов на выбор для следующей обработки, в
 * случае, если этот список не пустой пушим данную вершину обратно в стек и выбираем произвольное ребро из полученного
 * списка, добавляем его в список посещенных ребер и пушим в стек новую вершину, которая соединялась посредством
 * выбранного ребра с данной вершиной. В случае если список пуст мы не пушим ничего и тем самым на следующей операции
 * достаем предыдущую вершину, которую обрабатывали, тем саммы возвращаемся на шаг назад. Повторяем действия пока в
 * стеке есть вершины. <a href="https://habr.com/ru/articles/778202/">...</a> Можно ознакомиться с описанием алгоритма в
 * более наглядной форме.
 */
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
        Deque<Integer> flowOfVertex = new ArrayDeque<>();
        Set<Edge> usingInPathEdges = new HashSet<>();
        createGridMatrix(totalNumber, cols, rows, matrix);

        Random random = new Random();
        int randomVertex = random.nextInt(totalNumber);
        flowOfVertex.push(randomVertex);
        passedVertex.add(randomVertex);

        while (!flowOfVertex.isEmpty()) {
            int currentVertex = flowOfVertex.pop();
            List<Integer> edges = new ArrayList<>();
            for (int i = 0; i < totalNumber; i++) {
                if (matrix[currentVertex][i] == 1 && !usingInPathEdges.contains(new Edge(i, currentVertex))) {
                    if (passedVertex.contains(i)) {
                        matrix[currentVertex][i] = 0;
                        matrix[i][currentVertex] = 0;
                    } else {
                        edges.add(i);
                    }
                }
            }
            if (!edges.isEmpty()) {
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

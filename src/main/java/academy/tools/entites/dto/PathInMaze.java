package academy.tools.entites.dto;

import java.util.List;
import java.util.Set;

/**
 * Сущность лабиринт
 *
 * @param edges ребра содержащиеся в пути
 * @param vertexesInPath вершины содержащиеся в пути
 * @param vertexOfStart вершина начала пути
 * @param vertexOfEnd вершина конца пути
 */
public record PathInMaze(Set<Edge> edges, List<Integer> vertexesInPath, int vertexOfStart, int vertexOfEnd) {
    public void Add(Edge edge) {
        edges.add(edge);
    }

    public boolean containsInEdges(Edge edge) {
        return edges.contains(edge);
    }

    public boolean containsInVertexes(int vertex) {
        return vertexesInPath.contains(vertex);
    }
}

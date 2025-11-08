package academy.tools.entites.dto;

import java.util.Objects;

/**
 * Сущность ребро, соединяющее две вершины
 *
 * @param oneVertex первая вершина
 * @param twoVertex вторая вершина
 */
public record Edge(int oneVertex, int twoVertex) {

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Edge edge = (Edge) object;
        if (edge.oneVertex == this.oneVertex && edge.twoVertex == this.twoVertex) return true;
        return edge.twoVertex == this.oneVertex && edge.oneVertex == this.twoVertex;
    }

    @Override
    public int hashCode() {
        int v1 = Math.min(oneVertex, twoVertex);
        int v2 = Math.max(oneVertex, twoVertex);
        return Objects.hash(v1, v2);
    }
}

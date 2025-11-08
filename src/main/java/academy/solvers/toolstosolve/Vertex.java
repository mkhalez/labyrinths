package academy.solvers.toolstosolve;

/**
 * Сущность вершина содержит поле веса и булевое значение обработана ли эта вершина
 */
public class Vertex {
    public boolean passed;
    public int count;

    public Vertex(boolean passed, int count) {
        this.passed = passed;
        this.count = count;

    }
}

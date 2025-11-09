package academy.solvers.toolstosolve;

/**
 * Решает лабиринт алгоритмом A* это модифицированный алгоритм дейкстры в котором для вычисления какую вершину
 * обрабатывать берется не только расстояние до стартовой точки, но и рассчитывается примерное расстояние до конечной и
 * выбирается минимальное. Дополнительно в отличие от дейкстры алгоритм останавливает работу не только, когда вершины
 * обработаны, но и когда нужная вершина достигнута и вес этой вершины меньше, чем у всех остальных вершин. В остальном
 * реализация точь-в-точь как у дейкстры. Для расчета приблизительного расстояния от данной вершины до конечной
 * используется манхетансоке расстояние Ознакомиться с описанием алгоритма можно по ссылке <a
 * href="https://ru.wikipedia.org/wiki/A">...</a>*
 */
public class SolverByAStar extends AbstractSolver {
    public SolverByAStar(int[][] matrix, int rows, int cols) {
        super(matrix, rows, cols);
    }

    @Override
    protected int evaluateVertex(int index, Vertex[] vertexes, int endIdx) {
        int currentX = index / cols;
        int currentY = index % cols;
        int finishX = endIdx / cols;
        int finishY = endIdx % cols;
        return vertexes[index].count + Math.abs(currentX - finishX) + Math.abs(currentY - finishY);
    }

    @Override
    protected boolean endCondition(Vertex[] vertexes, int endIdx) {
        int endValue = vertexes[endIdx].count;
        for (Vertex v : vertexes) {
            if (!v.passed && v.count < endValue) return false;
        }
        return true;
    }
}

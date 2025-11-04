package academy.maze.dto;

/**
 * Координаты точки
 *
 * @param x
 * @param y
 */
public record Point(int x, int y) {
    @Override
    public String toString() {
        return "(" + x +"," + y + ")";
    }
}

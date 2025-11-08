package academy.tools.entites.dto;

/**
 * Сущность лабиринт
 *
 * @param adjacencyMatrix матрица смежности лабиринта
 * @param initialRows количество строк в матрице без коридоров и стен
 * @param initialCols количество столбцов в матрице без коридоров и стен
 */
public record Maze(int[][] adjacencyMatrix, int initialRows, int initialCols) {}

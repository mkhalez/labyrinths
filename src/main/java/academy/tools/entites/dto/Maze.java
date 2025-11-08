package academy.tools.entites.dto;

/**
 * Лабиринт.
 *
 * @param cells Массив ячеек лабиринта.
 */
public record Maze(int [][] adjacencyMatrix, int initialRows, int initialCols) {}

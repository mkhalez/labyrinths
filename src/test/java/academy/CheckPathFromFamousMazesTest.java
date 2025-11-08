package academy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.solvers.interfaces.Solver;
import academy.solvers.toolstosolve.CreatingMazeFromFile;
import academy.solvers.toolstosolve.SolverByDijkstra;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.dto.Point;
import java.util.List;
import org.junit.jupiter.api.Test;

public class CheckPathFromFamousMazesTest {
    @Test
    void threeByThreeMazeWithASCII() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result1_1.txt")
                .getPath();
        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByDijkstra(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(0, 0);
        Point end = new Point(2, 1);

        // Act

        PathInMaze pathOfSolving = solver.solve(start, end);

        // Assert
        assertEquals(4, pathOfSolving.vertexesInPath().size());
        assertEquals(List.of(0, 3, 6, 7), pathOfSolving.vertexesInPath());
    }

    @Test
    void filveByTwoMazeWithUnicodeAndRelief() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result1_2.txt")
                .getPath();
        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByDijkstra(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(4, 0);
        Point end = new Point(0, 0);

        // Act

        PathInMaze pathOfSolving = solver.solve(start, end);

        // Assert
        assertEquals(7, pathOfSolving.vertexesInPath().size());
        assertEquals(List.of(8, 9, 7, 5, 3, 1, 0), pathOfSolving.vertexesInPath());
    }

    @Test
    void oneByThreeMazeWithUnicode() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result1_3.txt")
                .getPath();
        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByDijkstra(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(0, 0);
        Point end = new Point(0, 4);

        // Act

        PathInMaze pathOfSolving = solver.solve(start, end);

        // Assert
        assertEquals(5, pathOfSolving.vertexesInPath().size());
        assertEquals(List.of(0, 1, 2, 3, 4), pathOfSolving.vertexesInPath());
    }
}

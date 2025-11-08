package academy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.solvers.interfaces.Solver;
import academy.solvers.toolstosolve.CreatingMazeFromFile;
import academy.solvers.toolstosolve.SolverByAStar;
import academy.solvers.toolstosolve.SolverByDijkstra;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.dto.Point;
import java.util.List;
import org.junit.jupiter.api.Test;

public class OptimalPathWithMultiplePathsTest {
    @Test
    void fiveByFiveMazeWithUnicodeByDijkstra() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result2_1.txt")
                .getPath();
        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByDijkstra(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(2, 0);
        Point end = new Point(1, 1);

        // Act

        PathInMaze pathOfSolving = solver.solve(start, end);

        // Assert
        assertEquals(3, pathOfSolving.vertexesInPath().size());
        assertEquals(List.of(10, 5, 6), pathOfSolving.vertexesInPath());
    }

    @Test
    void fiveByFiveMazeWithUnicodeByAstar() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result2_2.txt")
                .getPath();
        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByAStar(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(3, 1);
        Point end = new Point(2, 2);

        // Act

        PathInMaze pathOfSolving = solver.solve(start, end);

        // Assert
        assertEquals(3, pathOfSolving.vertexesInPath().size());
        assertEquals(List.of(13, 9, 10), pathOfSolving.vertexesInPath());
    }

    @Test
    void threeByTwoMazeWithUnicodeByAstar() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result2_3.txt")
                .getPath();
        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByAStar(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(2, 0);
        Point end = new Point(0, 0);

        // Act

        PathInMaze pathOfSolving = solver.solve(start, end);

        // Assert
        assertEquals(3, pathOfSolving.vertexesInPath().size());
        assertEquals(List.of(4, 2, 0), pathOfSolving.vertexesInPath());
    }
}

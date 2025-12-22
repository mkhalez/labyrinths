package academy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.solvers.interfaces.Solver;
import academy.solvers.toolstosolve.CreatingMazeFromFile;
import academy.solvers.toolstosolve.SolverByAStar;
import academy.solvers.toolstosolve.SolverByDijkstra;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.MazeConfigurationForBuilder;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.dto.Point;
import academy.tools.entites.makers.MazeStringBuilder;
import org.junit.jupiter.api.Test;

public class CheckCorrectStringWithStartAndEndTest {
    @Test
    void threeByThreeWithASCIIByDijkstra() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result3_2.txt")
                .getPath();

        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByDijkstra(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(0, 2);
        Point end = new Point(2, 2);

        // Act
        PathInMaze pathOfSolving = solver.solve(start, end);
        String result = MazeStringBuilder.create(
                new MazeConfigurationForBuilder(maze, pathOfSolving, "#", " ", "O", "X", ".", "*", "%"));
        String answer = "#######\n" + "#   #O#\n" + "### #.#\n" + "#    .#\n" + "### #.#\n" + "#   #X#\n" + "#######\n";

        // Assert
        assertTrue(result.equals(answer));
    }

    @Test
    void threeByTwoWithUnicodeByAstar() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result3_1.txt")
                .getPath();

        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByAStar(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(0, 0);
        Point end = new Point(2, 0);

        // Act
        PathInMaze pathOfSolving = solver.solve(start, end);
        String result = MazeStringBuilder.create(new MazeConfigurationForBuilder(
                maze,
                pathOfSolving,
                "\uD83C\uDF33",
                "\u3000",
                "\uD83E\uDDCD",
                "❌",
                "\uD83D\uDFE4",
                "\uD83E\uDE99",
                "\uD83D\uDEA7"));

        String answer = "" + "\uD83C\uDF33\uD83C\uDF33\uD83C\uDF33\uD83C\uDF33\uD83C\uDF33\n"
                + "\uD83C\uDF33\uD83E\uDDCD\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33\uD83D\uDFE4\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33\uD83D\uDFE4　　\uD83C\uDF33\n"
                + "\uD83C\uDF33\uD83D\uDFE4\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33❌\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33\uD83C\uDF33\uD83C\uDF33\uD83C\uDF33\uD83C\uDF33\n";

        // Assert
        assertTrue(result.equals(answer));
    }

    @Test
    void fourByFourWithASCIIByDijkstra() {
        // Arrange
        String path = CreatingMazeFromFile.class
                .getClassLoader()
                .getResource("test_cases/test_result3_3.txt")
                .getPath();

        Maze maze = CreatingMazeFromFile.createMaze(path);
        Solver solver = new SolverByDijkstra(maze.adjacencyMatrix(), maze.initialRows(), maze.initialCols());
        Point start = new Point(3, 2);
        Point end = new Point(1, 1);

        // Act

        PathInMaze pathOfSolving = solver.solve(start, end);
        String result = MazeStringBuilder.create(
                new MazeConfigurationForBuilder(maze, pathOfSolving, "#", " ", "O", "X", ".", "*", "%"));
        String answer = "#########\n" + "# #     #\n"
                + "# ### # #\n"
                + "#  X..# #\n"
                + "# # #.# #\n"
                + "# # #.# #\n"
                + "# # #.# #\n"
                + "# # #O# #\n"
                + "#########\n";

        // Assert
        assertTrue(result.equals(answer));
    }
}

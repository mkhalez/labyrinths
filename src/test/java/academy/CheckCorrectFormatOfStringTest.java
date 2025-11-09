package academy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.generators.algoforgenerate.GeneratorByDFS;
import academy.generators.algoforgenerate.GeneratorByPrim;
import academy.generators.interfaces.Generator;
import academy.solvers.interfaces.Solver;
import academy.solvers.toolstosolve.CreatingMazeFromFile;
import academy.solvers.toolstosolve.SolverByDijkstra;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.dto.Point;
import academy.tools.entites.makers.MazeStringBuilder;
import java.util.ArrayList;
import java.util.HashSet;
import org.junit.jupiter.api.Test;

public class CheckCorrectFormatOfStringTest {
    @Test
    void oneByOneWithASCIIByDFS() {
        // Arrange
        Generator generator = new GeneratorByDFS(1, 1);
        Maze maze = generator.generate();

        // Act
        String result = MazeStringBuilder.create(
                maze, new PathInMaze(new HashSet<>(), new ArrayList<>(), -1, -1), "#", " ", "O", "X", ".", "*", "%");
        // String result = CreatingStringFromMaze.create(maze, "#", " ", "*", "%");

        // Assert
        assertEquals("###\n# #\n###\n", result);
    }

    @Test
    void fiveByOneWithUnicodeByPrim() {
        // Arrange
        Generator generator = new GeneratorByPrim(5, 1);
        Maze maze = generator.generate();

        // Act
        String result = MazeStringBuilder.create(
                maze,
                new PathInMaze(new HashSet<>(), new ArrayList<>(), -1, -1),
                "\uD83C\uDF33",
                "\u3000",
                "0",
                "X",
                "/",
                "\uD83E\uDE99",
                "\uD83D\uDEA7");
        // String result = CreatingStringFromMaze.create(maze, "\uD83C\uDF33", "\u3000", "\uD83E\uDE99",
        // "\uD83D\uDEA7");
        String answer = "\uD83C\uDF33\uD83C\uDF33\uD83C\uDF33\n" + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33　\uD83C\uDF33\n"
                + "\uD83C\uDF33\uD83C\uDF33\uD83C\uDF33\n";

        // Assert
        assertEquals(answer, result);
    }

    @Test
    void twoByTwoWithASCIIByDFS() {
        // Arrange
        Generator generator = new GeneratorByPrim(2, 2);
        Maze maze = generator.generate();

        // Act
        String result = MazeStringBuilder.create(
                maze, new PathInMaze(new HashSet<>(), new ArrayList<>(), -1, -1), "#", " ", "O", "X", ".", "*", "%");
        // String result = CreatingStringFromMaze.create(maze, "#", " ", "*", "%");
        String firstOption = "#####\n" + "# # #\n" + "# # #\n" + "#   #\n" + "#####\n";
        String secondOption = "#####\n" + "#   #\n" + "# # #\n" + "# # #\n" + "#####\n";
        String thirdOption = "#####\n" + "#   #\n" + "### #\n" + "#   #\n" + "#####\n";
        String fouthOption = "#####\n" + "#   #\n" + "# ###\n" + "#   #\n" + "#####\n";

        // Assert
        assertTrue(result.equals(firstOption)
                || result.equals(secondOption)
                || result.equals(thirdOption)
                || result.equals(fouthOption));
    }

    @Test
    void threeByThreeWithASCIIByAstar() {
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
        String result = MazeStringBuilder.create(maze, pathOfSolving, "#", " ", "O", "X", ".", "*", "%");

        // String result = CreatingStringFromMazeWithPath.create(maze, pathOfSolving, "#", " ", "O", "X", ".");

        String answer = "#######\n" + "#O  # #\n" + "#.### #\n" + "#.#   #\n" + "#.### #\n" + "#..X  #\n" + "#######\n";

        // Assert
        assertTrue(result.equals(answer));
    }
}

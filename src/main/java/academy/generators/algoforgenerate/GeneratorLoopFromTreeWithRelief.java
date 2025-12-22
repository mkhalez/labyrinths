package academy.generators.algoforgenerate;

import academy.generators.interfaces.Generator;
import academy.tools.entites.dto.Maze;
import java.util.Random;

/**
 * Алгоритм сперва создает идеальный лабиринт, затем изменяет веса ребер со значением 1 на 5, это значение прохода,
 * затем делает его не идеальным добавляя пустоты(ребро 5), бустеры(3), преграды(7), тем самым может получиться что
 * визуально самый короткий путь не будет самым коротким в графе
 */
public class GeneratorLoopFromTreeWithRelief implements Generator {
    private final int rows;
    private final int cols;
    private final Random random = new Random();

    public GeneratorLoopFromTreeWithRelief(int height, int width) {
        rows = height;
        cols = width;
    }

    @Override
    public Maze generate() {
        Generator firtstGenerator = new GeneratorByPrim(rows, cols);
        Maze mazeToProcess = firtstGenerator.generate();
        for (int i = 0; i < mazeToProcess.adjacencyMatrix().length; i++) {
            for (int j = 0; j < mazeToProcess.adjacencyMatrix()[0].length; j++) {
                if (mazeToProcess.adjacencyMatrix()[i][j] == 1) mazeToProcess.adjacencyMatrix()[i][j] = 5;
            }
        }
        fillCellWithRandomSurface(mazeToProcess, 0);
        fillCellWithRandomSurface(mazeToProcess, 1);

        return mazeToProcess;
    }

    private void fillCellWithRandomSurface(Maze mazeToProcess, int variation) {
        int totalNumber = cols * rows;
        int numberOfDeleteWall = (int) (3 * totalNumber);
        while (numberOfDeleteWall != 0) {
            int randomCols = random.nextInt(totalNumber);
            int randomRows = random.nextInt(totalNumber);
            if (variation == 0) {
                mazeToProcess.adjacencyMatrix()[randomRows][randomCols] = 5;
                mazeToProcess.adjacencyMatrix()[randomCols][randomRows] = 5;
            } else {
                if (numberOfDeleteWall % 2 == 0 && mazeToProcess.adjacencyMatrix()[randomRows][randomCols] != 3) {
                    mazeToProcess.adjacencyMatrix()[randomRows][randomCols] = 7;
                    mazeToProcess.adjacencyMatrix()[randomCols][randomRows] = 7;
                } else if (mazeToProcess.adjacencyMatrix()[randomRows][randomCols] != 7) {
                    mazeToProcess.adjacencyMatrix()[randomRows][randomCols] = 3;
                    mazeToProcess.adjacencyMatrix()[randomCols][randomRows] = 3;
                }
            }

            numberOfDeleteWall--;
        }
    }
}

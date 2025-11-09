package academy.generators.algoforgenerate;

import academy.generators.interfaces.Generator;
import academy.tools.entites.dto.Maze;
import java.util.Random;

/**
 * Генерация не идеального лабиринта в котором могут быть несколько путей до одной вершины сначала с помощью Прима
 * создаем идеальный лабиринт, а потом произвольно удаляем стенки. Количество удаленных стенок от 0 до 0.8 * количество
 * строк * количество столбцов матрицы, без коридоров и стен.
 */
public class GeneratorLoopFromTree implements Generator {
    private final int rows;
    private final int cols;
    private final Random random = new Random();

    public GeneratorLoopFromTree(int height, int width) {
        rows = height;
        cols = width;
    }

    @Override
    public Maze generate() {
        Generator firtstGenerator = new GeneratorByPrim(rows, cols);
        Maze mazeToProcess = firtstGenerator.generate();
        int totalNumber = cols * rows;
        int numberOfDeleteWall = (int) (0.8 * totalNumber);
        while (numberOfDeleteWall != 0) {
            int randomCols = random.nextInt(totalNumber);
            int randomRows = random.nextInt(totalNumber);
            mazeToProcess.adjacencyMatrix()[randomRows][randomCols] = 1;
            mazeToProcess.adjacencyMatrix()[randomCols][randomRows] = 1;
            numberOfDeleteWall--;
        }
        return mazeToProcess;
    }
}

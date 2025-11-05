package academy.generators;

import academy.generators.algoforgenerate.GeneratorByDFS;
import academy.generators.algoforgenerate.GeneratorByPrim;
import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.interfaces.ControllerToGenerate;
import academy.generators.interfaces.Generator;
import academy.generators.interfaces.Presentation;
import academy.maze.dto.Maze;
import academy.tools.Printer;

public class ControllerToGenerateImpl implements ControllerToGenerate {
    private final AppConfigForGenerate config;
    private Generator generator;
    private Presentation presenator;
    private Maze maze;

    public ControllerToGenerateImpl(AppConfigForGenerate config) {
        this.config = config;
    }

    @Override
    public boolean validate() {
        if(config.width() < 1 || config.width() > 75 ||
            config.height() < 1 || config.height() > 75) return false;

        switch (config.algorithm()){
            case "prim":
                generator = new GeneratorByPrim(config.height(), config.width());
                break;
            case "dfs":
                generator = new GeneratorByDFS(config.height(), config.width());
                break;
            default:
                return false;
        }

        return true;
    }

    @Override
    public void generate() {
        maze = generator.generate();
    }

    @Override
    public void presentation() {
        int rows = config.height();
        int cols = config.width();
        String surface = config.surface().getSurface();
        String space = config.surface().getSpace();
        StringBuilder result = new StringBuilder(surface.repeat(cols * 2 + 1) + "\n");
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                if(j == 0) result.append(surface);
                result.append(space);
                if(j == cols - 1) {
                    result.append(surface).append("\n");

                    if(i == rows - 1) {
                        result.append(surface.repeat(cols * 2 + 1)).append("\n");
                        continue;
                    };

                    result.append(surface);

                    for(int k = 0, indexOfCellToCompare = 0; k < cols * 2 - 1; k++) {
                        if(k % 2 == 1) {
                            result.append(surface);
                            continue;
                        }
                        int upperIndexInMatrix = i * cols + indexOfCellToCompare;
                        int lowerIndexInMatrix = (i + 1) * cols + indexOfCellToCompare;
                        if(maze.adjacencyMatrix()[upperIndexInMatrix][lowerIndexInMatrix] == 1) result.append(space);
                        else result.append(surface);
                        indexOfCellToCompare++;
                    }
                    result.append(surface).append("\n");

                    continue;
                }

                int response = maze.adjacencyMatrix()[i * cols + j][i * cols + j + 1];
                switch (response) {
                    case 0:
                        result.append(surface);
                        break;

                    case 1:
                        result.append(space);
                        break;
                }
            }
        }

        Printer.printing(result.toString());
    }

}

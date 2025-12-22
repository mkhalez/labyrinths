package academy.generators;

import academy.generators.algoforgenerate.GeneratorByDFS;
import academy.generators.algoforgenerate.GeneratorByPrim;
import academy.generators.algoforgenerate.GeneratorLoopFromTree;
import academy.generators.algoforgenerate.GeneratorLoopFromTreeWithRelief;
import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.interfaces.ControllerToGenerate;
import academy.generators.interfaces.Generator;
import academy.generators.toolstodisplay.enteties.DisplayInConsoleAfterGenerate;
import academy.generators.toolstodisplay.enteties.DisplayInFileAfterGenerate;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.TypeOfSurfaces;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ControllerToGenerateImpl implements ControllerToGenerate {
    private AppConfigForGenerate config;
    private Generator generator;
    private OutputHandlerAfterGenerate displayer;
    private Maze maze;

    public ControllerToGenerateImpl(AppConfigForGenerate config) {
        this.config = config;
    }

    @Override
    public boolean validate() {
        final String PRIM = "prim";
        final String DFS = "dfs";
        final String MAZE_WITH_LOOP = "mazewithloop";
        final String MAZE_WITH_LOOP_AND_RELIEF = "mazewithloopandrelief";
        final String POINT_TXT = ".txt";

        if (config.surface() == null)
            config = new AppConfigForGenerate(
                    config.algorithm(), config.width(), config.height(), config.output(), TypeOfSurfaces.ASCII);

        if (config.width() < 1 || config.width() > 75 || config.height() < 1 || config.height() > 75) return false;

        switch (config.algorithm()) {
            case PRIM:
                generator = new GeneratorByPrim(config.height(), config.width());
                break;
            case DFS:
                generator = new GeneratorByDFS(config.height(), config.width());
                break;
            case MAZE_WITH_LOOP:
                generator = new GeneratorLoopFromTree(config.height(), config.width());
                break;
            case MAZE_WITH_LOOP_AND_RELIEF:
                generator = new GeneratorLoopFromTreeWithRelief(config.height(), config.width());
                break;
            default:
                return false;
        }

        if (config.output() == null) {
            displayer = new DisplayInConsoleAfterGenerate();
            return true;
        }

        if (!config.output().endsWith(POINT_TXT)) {
            config = new AppConfigForGenerate(
                    config.algorithm(), config.width(), config.height(), config.output() + ".txt", config.surface());
        }

        Path filePath = Path.of(config.output());
        try {
            Path parent = filePath.getParent();
            if (parent != null && Files.notExists(parent)) {
                Files.createDirectories(parent);
            }

            if (Files.notExists(filePath)) {
                Files.createFile(filePath);
            }

            try (var ignored =
                    Files.newBufferedWriter(filePath, StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {}
        } catch (IOException e) {
            return false;
        }

        displayer = new DisplayInFileAfterGenerate();
        return true;
    }

    @Override
    public void generate() {
        maze = generator.generate();
    }

    @Override
    public void presentation() {
        displayer.display(maze, config);
    }
}

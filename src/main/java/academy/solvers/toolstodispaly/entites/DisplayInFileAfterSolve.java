package academy.solvers.toolstodispaly.entites;

import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.toolstodispaly.interfaces.OutputHandlerAfterSolve;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class DisplayInFileAfterSolve implements OutputHandlerAfterSolve {
    @Override
    public void display(Maze maze, AppConfigForSolve config, PathInMaze path) {
        String result = CreatingStringFromMazeWithPath.create(
                maze,
                path,
                config.surface().getSurface(),
                config.surface().getSpace(),
                config.surface().getStartPoint(),
                config.surface().getEndPoint(),
                config.surface().getSymbolOfPath());

        Path outputPath = Paths.get(config.output());

        try (BufferedWriter writer = Files.newBufferedWriter(
            outputPath,
            StandardOpenOption.CREATE,
            StandardOpenOption.WRITE,
            StandardOpenOption.TRUNCATE_EXISTING)) {
            writer.write(result);
        } catch (IOException e) {

        }
    }
}

package academy.solvers.toolstodispaly.entites;

import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.toolstodispaly.interfaces.OutputHandlerAfterSolve;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.MazeConfigurationForBuilder;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.makers.MazeStringBuilder;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class DisplayInFileAfterSolve implements OutputHandlerAfterSolve {
    @Override
    public void display(Maze maze, AppConfigForSolve config, PathInMaze path) {

        String result = MazeStringBuilder.create(new MazeConfigurationForBuilder(
                maze,
                path,
                config.surface().getSurface(),
                config.surface().getSpace(),
                config.surface().getStartPoint(),
                config.surface().getEndPoint(),
                config.surface().getSymbolOfPath(),
                config.surface().getBooster(),
                config.surface().getBarrier()));

        Path outputPath = Path.of(config.output());

        try (BufferedWriter writer = Files.newBufferedWriter(
                outputPath,
                StandardOpenOption.CREATE,
                StandardOpenOption.WRITE,
                StandardOpenOption.TRUNCATE_EXISTING)) {
            writer.write(result);
        } catch (IOException e) {
            System.out.println("error of displaying");
        }
    }
}

package academy.solvers.toolstodispaly.entites;

import academy.generators.toolstodisplay.enteties.CreatingStringFromMaze;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.toolstodispaly.interfaces.OutputHandlerAfterSolve;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class DisplayInFileAfterSolve implements OutputHandlerAfterSolve {
    @Override
    public void display(Maze maze, AppConfigForSolve config, Path path) {
        String result = CreatingStringFromMazeWithPath.create(maze,
            path, config.surface().getSurface(), config.surface().getSpace(),
            config.surface().getStartPoint(), config.surface().getEndPoint(),
            config.surface().getSymbolOfPath());

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(config.output(), false)))
        {
            writer.write(result);
        } catch (IOException _) {

        }
    }
}

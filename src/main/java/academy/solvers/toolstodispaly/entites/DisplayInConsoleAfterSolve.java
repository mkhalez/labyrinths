package academy.solvers.toolstodispaly.entites;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.maze.dto.Maze;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.maze.dto.Path;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.toolstodispaly.interfaces.OutputHandlerAfterSolve;
import academy.tools.entites.Printer;

public class DisplayInConsoleAfterSolve implements OutputHandlerAfterSolve {
    @Override
    public void display(Maze maze, AppConfigForSolve config, Path path) {
        Printer.printing(CreatingStringFromMazeWithPath.create(maze,
            path, config.surface().getSurface(), config.surface().getSpace(),
            config.surface().getStartPoint(), config.surface().getEndPoint(),
            config.surface().getSymbolOfPath()));
    }
}

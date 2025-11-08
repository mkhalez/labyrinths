package academy.solvers.toolstodispaly.entites;

import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.toolstodispaly.interfaces.OutputHandlerAfterSolve;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.makers.Printer;

public class DisplayInConsoleAfterSolve implements OutputHandlerAfterSolve {
    @Override
    public void display(Maze maze, AppConfigForSolve config, PathInMaze path) {
        Printer.printing(CreatingStringFromMazeWithPath.create(
                maze,
                path,
                config.surface().getSurface(),
                config.surface().getSpace(),
                config.surface().getStartPoint(),
                config.surface().getEndPoint(),
                config.surface().getSymbolOfPath()));
    }
}

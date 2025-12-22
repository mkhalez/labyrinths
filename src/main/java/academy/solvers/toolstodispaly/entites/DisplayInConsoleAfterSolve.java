package academy.solvers.toolstodispaly.entites;

import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.toolstodispaly.interfaces.OutputHandlerAfterSolve;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.MazeConfigurationForBuilder;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.makers.MazeStringBuilder;

public class DisplayInConsoleAfterSolve implements OutputHandlerAfterSolve {
    @Override
    public void display(Maze maze, AppConfigForSolve config, PathInMaze path) {

        System.out.println(MazeStringBuilder.create(new MazeConfigurationForBuilder(
                maze,
                path,
                config.surface().getSurface(),
                config.surface().getSpace(),
                config.surface().getStartPoint(),
                config.surface().getEndPoint(),
                config.surface().getSymbolOfPath(),
                config.surface().getBooster(),
                config.surface().getBarrier())));
    }
}

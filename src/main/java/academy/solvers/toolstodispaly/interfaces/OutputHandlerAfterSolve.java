package academy.solvers.toolstodispaly.interfaces;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.solvers.appconfig.AppConfigForSolve;

public interface OutputHandlerAfterSolve {
    void display(Maze maze, AppConfigForSolve config, Path path);
}

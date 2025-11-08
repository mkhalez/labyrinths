package academy.solvers.toolstodispaly.interfaces;

import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.Path;
import academy.solvers.appconfig.AppConfigForSolve;

public interface OutputHandlerAfterSolve {
    void display(Maze maze, AppConfigForSolve config, Path path);
}

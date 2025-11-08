package academy.solvers.toolstodispaly.interfaces;

import academy.solvers.appconfig.AppConfigForSolve;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.Path;

public interface OutputHandlerAfterSolve {
    void display(Maze maze, AppConfigForSolve config, Path path);
}

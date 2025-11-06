package academy.generators.toolstodisplay.interfaces;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.maze.dto.Maze;

public interface OutputHandlerAfterGenerate {
    void display(Maze maze, AppConfigForGenerate config);
}

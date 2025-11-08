package academy.generators.toolstodisplay.interfaces;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.tools.entites.dto.Maze;

public interface OutputHandlerAfterGenerate {
    void display(Maze maze, AppConfigForGenerate config);
}

package academy.generators.toolstodisplay.enteties;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.maze.dto.Maze;
import academy.tools.entites.Printer;

public class DisplayInConsoleAfterGenerate implements OutputHandlerAfterGenerate {
    @Override
    public void display(Maze maze, AppConfigForGenerate config) {
        Printer.printing(CreatingStringFromMaze.display(maze,
            config.surface().getSurface(), config.surface().getSpace()));
    }
}

package academy.generators.toolstodisplay.enteties;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.makers.Printer;

public class DisplayInConsoleAfterGenerate implements OutputHandlerAfterGenerate {
    @Override
    public void display(Maze maze, AppConfigForGenerate config) {
        Printer.printing(CreatingStringFromMaze.create(
                maze,
                config.surface().getSurface(),
                config.surface().getSpace(),
                config.surface().getBooster(),
                config.surface().getBarrier()));
    }
}

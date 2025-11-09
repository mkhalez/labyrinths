package academy.generators.toolstodisplay.enteties;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.makers.MazeStringBuilder;
import academy.tools.entites.makers.Printer;
import java.util.ArrayList;
import java.util.HashSet;

public class DisplayInConsoleAfterGenerate implements OutputHandlerAfterGenerate {
    @Override
    public void display(Maze maze, AppConfigForGenerate config) {

        Printer.printing(MazeStringBuilder.create(
                maze,
                new PathInMaze(new HashSet<>(), new ArrayList<>(), -1, -1),
                config.surface().getSurface(),
                config.surface().getSpace(),
                config.surface().getStartPoint(),
                config.surface().getEndPoint(),
                config.surface().getSymbolOfPath(),
                config.surface().getBooster(),
                config.surface().getBarrier()));
    }
}

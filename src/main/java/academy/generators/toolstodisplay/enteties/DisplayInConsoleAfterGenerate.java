package academy.generators.toolstodisplay.enteties;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.makers.Printer;

public class DisplayInConsoleAfterGenerate extends AbstractDisplayAfterGenerate {

    @Override
    public void display(Maze maze, AppConfigForGenerate config) {
        Printer.printing(buildMazeString(maze, config));
    }
}

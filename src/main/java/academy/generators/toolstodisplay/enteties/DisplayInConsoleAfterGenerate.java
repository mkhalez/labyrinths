package academy.generators.toolstodisplay.enteties;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.tools.entites.dto.Maze;

public class DisplayInConsoleAfterGenerate extends AbstractDisplayAfterGenerate {

    @Override
    public void display(Maze maze, AppConfigForGenerate config) {
        System.out.println(buildMazeString(maze, config));
    }
}

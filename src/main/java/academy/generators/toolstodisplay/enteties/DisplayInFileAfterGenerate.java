package academy.generators.toolstodisplay.enteties;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.maze.dto.Maze;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class DisplayInFileAfterGenerate implements OutputHandlerAfterGenerate {
    @Override
    public void display(Maze maze, AppConfigForGenerate config) {
        String result = CreatingStringFromMaze.display(maze,
            config.surface().getSurface(), config.surface().getSpace());

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(config.output(), false)))
        {
            writer.write(result);
        } catch (IOException _) {

        }
    }
}

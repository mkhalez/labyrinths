package academy.generators.toolstodisplay.enteties;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.tools.entites.dto.Maze;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class DisplayInFileAfterGenerate implements OutputHandlerAfterGenerate {
    @Override
    public void display(Maze maze, AppConfigForGenerate config) {
        String result = CreatingStringFromMaze.create(
                maze,
                config.surface().getSurface(),
                config.surface().getSpace(),
                config.surface().getBooster(),
                config.surface().getBarrier());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(config.output(), false))) {
            writer.write(result);
        } catch (IOException e) {

        }
    }
}

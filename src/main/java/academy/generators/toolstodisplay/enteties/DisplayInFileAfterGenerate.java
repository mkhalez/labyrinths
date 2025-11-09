package academy.generators.toolstodisplay.enteties;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.makers.Printer;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class DisplayInFileAfterGenerate implements OutputHandlerAfterGenerate {
    @Override
    public void display(Maze maze, AppConfigForGenerate config) {
        String result = CreatingStringFromMaze.create(
                maze,
                config.surface().getSurface(),
                config.surface().getSpace(),
                config.surface().getBooster(),
                config.surface().getBarrier());

        Path filePath = Path.of(config.output());

        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath, StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING)) {
            writer.write(result);
        } catch (IOException e) {
            Printer.printing("error of displaying");
        }
    }
}

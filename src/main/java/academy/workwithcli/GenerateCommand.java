package academy.workwithcli;

import academy.generators.ControllerToGenerateImpl;
import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.interfaces.ControllerToGenerate;
import academy.tools.entites.dto.TypeOfSurfaces;
import academy.tools.entites.makers.TypeOfSurfacesConverterFromCLI;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import picocli.CommandLine;

/** Обработчик аргументов командной строки при указании подкоманды генерации */
@CommandLine.Command(
        name = "generate",
        description = "Generate a maze with specified algorithm and dimensions.",
        version = "1.0.0")
public class GenerateCommand implements Runnable {

    private AppConfigForGenerate config;
    private static final ObjectReader YAML_READER =
            new ObjectMapper(new YAMLFactory()).findAndRegisterModules().reader();

    public GenerateCommand() {}

    public GenerateCommand(AppConfigForGenerate config) {
        this.config = config;
    }

    @CommandLine.Option(
            names = {"-a", "--algorithm"},
            description = "algorithm to generate(prim, dfs, mazewithloop, mazewithloopandrelief)")
    private String algorithm;

    @CommandLine.Option(
            names = {"--width", "-w"},
            description = "the width of the maze matrix " + "without corridors and walls <=75")
    private int width;

    @CommandLine.Option(
            names = {"--height", "-h"},
            description = "the height of the maze matrix " + "without corridors and walls <=75")
    private int height;

    @CommandLine.Option(
            names = {"--output", "-o"},
            description = "the name of the file in which to " + "display the result (optional)")
    private String output;

    @CommandLine.Option(
            names = {"--surface"},
            description = "type of surface to preset maze(ASCII, GRAY_WALL)",
            converter = {TypeOfSurfacesConverterFromCLI.class})
    private TypeOfSurfaces surface;

    @CommandLine.Option(
            names = {"--config"},
            description = "YAML configuration file for generation")
    private String configFileName;

    @Override
    public void run() {
        boolean successfulOperationOfYAML = true;
        if (configFileName != null) {
            if (!configFileName.endsWith(".yaml")) configFileName += ".yaml";
            Path filePath = Path.of(configFileName);
            if (!Files.exists(filePath)) successfulOperationOfYAML = false;
            try {
                var map = YAML_READER.readValue(Files.newBufferedReader(filePath), Map.class);
                if (!map.containsKey("algorithm")
                        || !map.containsKey("width")
                        || !map.containsKey("height")
                        || !map.containsKey("surface")) {
                    successfulOperationOfYAML = false;
                } else {
                    config = YAML_READER.readValue(Files.newBufferedReader(filePath), AppConfigForGenerate.class);
                }
            } catch (IOException e) {
                successfulOperationOfYAML = false;
            }
        }
        if (!successfulOperationOfYAML && configFileName != null) {
            System.out.println("invalid YAML config");
            return;
        } else if (configFileName == null) {
            config = loadConfig();
        }

        ControllerToGenerate controller = new ControllerToGenerateImpl(config);
        controller.execute();
    }

    private AppConfigForGenerate loadConfig() {
        return new AppConfigForGenerate(algorithm, width, height, output, surface);
    }
}

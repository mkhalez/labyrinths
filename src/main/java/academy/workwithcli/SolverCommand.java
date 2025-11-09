package academy.workwithcli;

import academy.solvers.ControllerToSolveImpl;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.interfaces.ControllerToSolve;
import academy.tools.entites.dto.Point;
import academy.tools.entites.dto.TypeOfSurfaces;
import academy.tools.entites.makers.PointConverterFromCLI;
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

/** Обработчик аргументов командной строки при указании подкоманды решения */
@CommandLine.Command(
        name = "solve",
        description = "Solve a maze with specified algorithm and points.",
        version = "1.0.0")
public class SolverCommand implements Runnable {
    private AppConfigForSolve config;
    private static final ObjectReader YAML_READER =
            new ObjectMapper(new YAMLFactory()).findAndRegisterModules().reader();
    private Point start;
    private Point end;

    public SolverCommand() {}

    public SolverCommand(AppConfigForSolve config) {
        this.config = config;
    }

    @CommandLine.Option(
            names = {"--algorithm", "-a"},
            description = "algorithm to find path(dijkstra, astar)")
    private String algorithm;

    @CommandLine.Option(
            names = {"--file", "-f"},
            description = "txt file with maze")
    private String nameofFileWithMaze;

    @CommandLine.Option(
            names = {"--start", "-s"},
            description = "start point, which is " + "located in the matrix " + "without corridors and walls")
    private String startPointString;

    @CommandLine.Option(
            names = {"--end", "-e"},
            description = "finish point, which is " + "located in the matrix " + "without corridors and walls")
    private String endPointString;

    @CommandLine.Option(
            names = {"--output", "-o"},
            description = "the name of the file in which to " + "display the result (optional)")
    private String output;

    @CommandLine.Option(
            names = {"--surface"},
            description = "type of surface to show maze(ASCII, GREY_WALL)",
            converter = {TypeOfSurfacesConverterFromCLI.class})
    private TypeOfSurfaces surface;

    @CommandLine.Option(
            names = {"--config", "-c"},
            description = "YAML configuration file for generation")
    private String configFileName;

    private AppConfigForSolve loadConfig() {
        return new AppConfigForSolve(algorithm, nameofFileWithMaze, start, end, output, surface);
    }

    @Override
    public void run() {
        try {
            start = new PointConverterFromCLI().convert(startPointString);
            end = new PointConverterFromCLI().convert(endPointString);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        boolean successfulOperationOfYAML = true;
        if (configFileName != null) {
            if (!configFileName.endsWith(".yaml")) configFileName += ".yaml";
            Path filePath = Path.of(configFileName);
            if (!Files.exists(filePath)) successfulOperationOfYAML = false;
            try {
                var map = YAML_READER.readValue(Files.newBufferedReader(filePath), Map.class);
                if (!map.containsKey("algorithm")
                        || !map.containsKey("start")
                        || !map.containsKey("end")
                        || !map.containsKey("surface")
                        || !map.containsKey("fileWithMaze")) {
                    successfulOperationOfYAML = false;
                } else {
                    config = YAML_READER.readValue(Files.newBufferedReader(filePath), AppConfigForSolve.class);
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

        ControllerToSolve controller = new ControllerToSolveImpl(config);
        controller.execute();
    }
}

package academy;

import academy.generators.ControllerToGenerateImpl;
import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.interfaces.ControllerToGenerate;
import academy.maze.dto.TypeOfSurfaces;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.maze.dto.Point;
import academy.tools.PointConverterFromCLI;
import academy.tools.TypeOfSurfacesConverterFromCLI;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * Класс нужен для обработки аргументов командной строки, используется фреймворк Picocli, с последующим преобразованием
 * данных в один из конфигурационных объектов.
 * Есть три режима работы:
 * 1) когда пользователь передает в качестве option название файла, который должен находиться в папке resources,
 * класс будет пытаться выгрузить значения в конфигурационный объект, одно из двух типов либо для генерации лабиринта,
 * либо для нахождения пути, в случае если файла не будет или содержимое в нем будет не корректно, пользователь
 * будет оповещен об ошибке и программа заканчивает выполнение, выводя help для пользователя.
 * 2) пользователь выбирает подкоманду generate и происходит составление конфигурационного объекта для генерации
 * 3) аналогично для решения лабиринта
 * Для двух последних вариантов работы, такой же механизм работы программы с некорректными данными.
 * В результате в класс менеджер один из двух конфигурационных объектов.
 * @author mkh_alez
 * @since 2025-11-04
 */

@Command(
    name = "app",
    mixinStandardHelpOptions = true,
    subcommands = {GenerateCommand.class, SolverCommand.class},
    description = "generation of maze and solve"
)
public class Application implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);
    private static final ObjectReader YAML_READER =
            new ObjectMapper(new YAMLFactory()).findAndRegisterModules().reader();

    @Option(
            names = {"-c", "--config"},
            description = "path to configuration YAML file")
    private String configFileName;

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {

        Object config = loadConfig(configFileName);
        if(config == null) {
            System.out.println("this file is not exist or doesn't have all fields: chose generate or solve, " +
                "or name of file which exist");
        }
        else if(config instanceof AppConfigForGenerate gConfig) {
            GenerateCommand generateCommand = new GenerateCommand(gConfig);
            generateCommand.run();
        } else {
            AppConfigForSolve sConfig = (AppConfigForSolve)config;
            SolverCommand solverCommand = new SolverCommand(sConfig);
            solverCommand.run();
        }
    }

    private Object loadConfig(String configFileName) {
        try {
            var resource = getClass().getClassLoader().getResource("start/"+ configFileName);
            if (resource == null) {
                return null;
            }

            File configFile = new File(resource.getFile());

            var map = YAML_READER.readValue(configFile, Map.class);
            if (map.containsKey("algorithm") && map.containsKey("width")
                && map.containsKey("height") && map.containsKey("surface")) {
                return YAML_READER.readValue(configFile, AppConfigForGenerate.class);
            } else if (map.containsKey("algorithm") && map.containsKey("start")
                && map.containsKey("end") && map.containsKey("surface")) {
                return YAML_READER.readValue(configFile, AppConfigForSolve.class);
            }
            return null;
        } catch (IOException e) {
            return null;
        }
    }
}

@Command(
    name = "generate",
    description = "generate maze",
    mixinStandardHelpOptions = true
)
class GenerateCommand implements Runnable {

    private AppConfigForGenerate config;

    public GenerateCommand() {}

    public GenerateCommand(AppConfigForGenerate config) {
        this.config = config;
    }

    @Option(names = {"--algorithm"},  required = true,
        description = "algorithm to generate(prim, dfs)")
    String algorithm;

    @Option(
        names = {"--width"}, required = true,
        description = "width of matrix with sensitive space"
    )
    int width;

    @Option(
        names = {"--height"}, required = true,
        description = "height of matrix with sensitive space"
    )
    int height;

    @Option(
        names = {"--output"}, description = "the name of the file to save the result to"
    )
    String output;

    @Option(
        names = {"--surface"}, required = true,
        description = "type of surface to preset maze(ASCII, GREY_WALL)",
        converter = {TypeOfSurfacesConverterFromCLI.class}
    )
    TypeOfSurfaces surface;

    @Override
    public void run() {
        if(config == null) config = loadConfig();

        ControllerToGenerate controller = new ControllerToGenerateImpl(config);
        System.out.println(controller.execute());
    }

    private AppConfigForGenerate loadConfig() {
        return new AppConfigForGenerate(algorithm, width, height, output, surface);
    }
}

@Command(
    name = "solve",
    description = "find path in maze",
    mixinStandardHelpOptions = true
)
class SolverCommand implements Runnable {
    private AppConfigForSolve config;

    public SolverCommand() {}

    public SolverCommand(AppConfigForSolve config) {
        this.config = config;
    }

    @Option(
        names = {"--algorithm"},
        required = true,
        description = "algorithm to find path"
    )
    String algorithm;

    @Option(
        names = {"--file"},
        required = true,
        description = "file with maze"
    )
    String nameofFileWithMaze;

    @Option(
        names = {"--start"},
        required = true,
        description = "start point",
        converter = {PointConverterFromCLI.class}
    )
    Point start;

    @Option(
        names = {"--end"},
        required = true,
        description = "finish point",
        converter = {PointConverterFromCLI.class}
    )
    Point end;

    @Option(
        names = {"--output"},
        description = "the name of the file to save the result to"
    )
    String output;

    @Option(
        names = {"--surface"}, required = true,
        description = "type of surface to preset maze(ASCII, GREY_WALL)",
        converter = {TypeOfSurfacesConverterFromCLI.class}
    )
    TypeOfSurfaces surface;

    private AppConfigForSolve loadConfig() {
        return new AppConfigForSolve(algorithm, nameofFileWithMaze, start, end, output, surface);
    }

    @Override
    public void run() {
        if(config == null) config = loadConfig();

        System.out.println("solve of us");
        System.out.println(config);
    }

}

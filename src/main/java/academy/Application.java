package academy;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.workwithcli.GenerateCommand;
import academy.workwithcli.SolverCommand;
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
    description = "app to generate and solve maze",
    version = "1.0.0"
)
public class Application implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);
    private static final ObjectReader YAML_READER =
            new ObjectMapper(new YAMLFactory()).findAndRegisterModules().reader();

    @Option(
            names = {"-c", "--config"},
            description = "specify the configuration YAML file")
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
                "or chose yaml file, which satisfies the requirements");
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

    private Object loadConfig(String fileName) {
        if(fileName == null) return null;
        if(!fileName.endsWith(".yaml")) fileName += ".yaml";
        File file = new File(fileName);
        if(!file.exists()) return null;
        try {
            var map = YAML_READER.readValue(file, Map.class);
            if (map.containsKey("algorithm") && map.containsKey("width")
                && map.containsKey("height") && map.containsKey("surface")) {
                return YAML_READER.readValue(file, AppConfigForGenerate.class);
            } else if (map.containsKey("algorithm") && map.containsKey("start")
                && map.containsKey("end") && map.containsKey("surface") && map.containsKey("fileWithMaze")) {
                return YAML_READER.readValue(file, AppConfigForSolve.class);
            }
            return null;
        } catch (IOException e) {
            return null;
        }
    }
}


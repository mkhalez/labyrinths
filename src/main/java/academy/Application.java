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
    name = "maze-app",
    mixinStandardHelpOptions = true,
    subcommands = {GenerateCommand.class, SolverCommand.class},
    description = "Maze generator and solver CLI application.",
    version = "1.0.0"
)
public class Application implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);
    private static final ObjectReader YAML_READER =
            new ObjectMapper(new YAMLFactory()).findAndRegisterModules().reader();

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        System.out.println("Use one of the subcommands: generate or solve");
    }
}


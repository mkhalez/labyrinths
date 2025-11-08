package academy.workwithcli;

import academy.generators.ControllerToGenerateImpl;
import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.interfaces.ControllerToGenerate;
import academy.tools.entites.dto.TypeOfSurfaces;
import academy.tools.entites.makers.TypeOfSurfacesConverterFromCLI;
import picocli.CommandLine;

@CommandLine.Command(
    name = "generate",
    description = "generate maze",
    mixinStandardHelpOptions = true,
    version = "1.0.0"
)
public class GenerateCommand implements Runnable {

    private AppConfigForGenerate config;

    public GenerateCommand() {
    }

    public GenerateCommand(AppConfigForGenerate config) {
        this.config = config;
    }

    @CommandLine.Option(names = {"--algorithm"}, required = true,
        description = "algorithm to generate(prim, dfs, mazewithloop, mazewithloopandrelief)")
    String algorithm;

    @CommandLine.Option(
        names = {"--width"}, required = true,
        description = "the width of the maze matrix " +
            "without corridors and walls"
    )
    int width;

    @CommandLine.Option(
        names = {"--height"}, required = true,
        description = "the height of the maze matrix " +
            "without corridors and walls"
    )
    int height;

    @CommandLine.Option(
        names = {"--output"},
        description = "the name of the file in which to " +
            "display the result (optional)"
    )
    String output;

    @CommandLine.Option(
        names = {"--surface"}, required = true,
        description = "type of surface to preset maze(ASCII, GRAY_WALL)",
        converter = {TypeOfSurfacesConverterFromCLI.class}
    )
    TypeOfSurfaces surface;

    @Override
    public void run() {
        if (config == null) config = loadConfig();

        ControllerToGenerate controller = new ControllerToGenerateImpl(config);
        boolean resultOfWork = controller.execute();
        if(resultOfWork) System.out.println("everything was successful");
        else System.out.println("the entered data is incorrect");

    }

    private AppConfigForGenerate loadConfig() {
        return new AppConfigForGenerate(algorithm, width, height, output, surface);
    }
}

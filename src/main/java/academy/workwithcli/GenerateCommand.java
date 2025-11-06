package academy.workwithcli;

import academy.generators.ControllerToGenerateImpl;
import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.interfaces.ControllerToGenerate;
import academy.maze.dto.TypeOfSurfaces;
import academy.tools.entites.TypeOfSurfacesConverterFromCLI;
import picocli.CommandLine;

@CommandLine.Command(
    name = "generate",
    description = "generate maze",
    mixinStandardHelpOptions = true
)
public class GenerateCommand implements Runnable {

    private AppConfigForGenerate config;

    public GenerateCommand() {
    }

    public GenerateCommand(AppConfigForGenerate config) {
        this.config = config;
    }

    @CommandLine.Option(names = {"--algorithm"}, required = true,
        description = "algorithm to generate(prim, dfs)")
    String algorithm;

    @CommandLine.Option(
        names = {"--width"}, required = true,
        description = "width of matrix with sensitive space"
    )
    int width;

    @CommandLine.Option(
        names = {"--height"}, required = true,
        description = "height of matrix with sensitive space"
    )
    int height;

    @CommandLine.Option(
        names = {"--output"}, description = "the name of the file to save the result to"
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
        System.out.println(controller.execute());
    }

    private AppConfigForGenerate loadConfig() {
        return new AppConfigForGenerate(algorithm, width, height, output, surface);
    }
}

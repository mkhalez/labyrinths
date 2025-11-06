package academy.workwithcli;

import academy.maze.dto.Point;
import academy.maze.dto.TypeOfSurfaces;
import academy.solvers.ControllerToSolveImpl;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.tools.entites.PointConverterFromCLI;
import academy.tools.entites.TypeOfSurfacesConverterFromCLI;
import picocli.CommandLine;

@CommandLine.Command(
    name = "solve",
    description = "find path in maze",
    mixinStandardHelpOptions = true
)
public class SolverCommand implements Runnable {
    private AppConfigForSolve config;

    public SolverCommand() {
    }

    public SolverCommand(AppConfigForSolve config) {
        this.config = config;
    }

    @CommandLine.Option(
        names = {"--algorithm"},
        required = true,
        description = "algorithm to find path"
    )
    String algorithm;

    @CommandLine.Option(
        names = {"--file"},
        required = true,
        description = "file with maze"
    )
    String nameofFileWithMaze;

    @CommandLine.Option(
        names = {"--start"},
        required = true,
        description = "start point",
        converter = {PointConverterFromCLI.class}
    )
    Point start;

    @CommandLine.Option(
        names = {"--end"},
        required = true,
        description = "finish point",
        converter = {PointConverterFromCLI.class}
    )
    Point end;

    @CommandLine.Option(
        names = {"--output"},
        description = "the name of the file to save the result to"
    )
    String output;

    @CommandLine.Option(
        names = {"--surface"},
        required = true,
        description = "type of surface to preset maze(ASCII, GREY_WALL)",
        converter = {TypeOfSurfacesConverterFromCLI.class}
    )
    TypeOfSurfaces surface;

    private AppConfigForSolve loadConfig() {
        return new AppConfigForSolve(algorithm, nameofFileWithMaze, start, end, output, surface);
    }

    @Override
    public void run() {
        if (config == null) config = loadConfig();

        ControllerToSolveImpl controller = new ControllerToSolveImpl(config);
        System.out.println(controller.execute());
    }

}

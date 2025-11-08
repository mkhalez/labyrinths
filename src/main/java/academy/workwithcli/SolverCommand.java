package academy.workwithcli;

import academy.tools.entites.dto.Point;
import academy.tools.entites.dto.TypeOfSurfaces;
import academy.solvers.ControllerToSolveImpl;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.tools.entites.makers.PointConverterFromCLI;
import academy.tools.entites.makers.TypeOfSurfacesConverterFromCLI;
import picocli.CommandLine;

@CommandLine.Command(
    name = "solve",
    description = "find path in maze",
    mixinStandardHelpOptions = true,
    version = "1.0.0"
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
        description = "algorithm to find path(dijkstra, astar)"
    )
    String algorithm;

    @CommandLine.Option(
        names = {"--file"},
        required = true,
        description = "txt file with maze"
    )
    String nameofFileWithMaze;

    @CommandLine.Option(
        names = {"--start"},
        required = true,
        description = "start point, which is " +
            "located in the matrix " +
            "without corridors and walls",
        converter = {PointConverterFromCLI.class}
    )
    Point start;

    @CommandLine.Option(
        names = {"--end"},
        required = true,
        description = "finish point, which is " +
            "located in the matrix " +
            "without corridors and walls",
        converter = {PointConverterFromCLI.class}
    )
    Point end;

    @CommandLine.Option(
        names = {"--output"},
        description = "the name of the file in which to " +
            "display the result (optional)"
    )
    String output;

    @CommandLine.Option(
        names = {"--surface"},
        required = true,
        description = "type of surface to show maze(ASCII, GREY_WALL)",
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
        boolean resultOfWork = controller.execute();
        if(resultOfWork) System.out.println("everything was successful");
        else System.out.println("the entered data is incorrect");
    }

}

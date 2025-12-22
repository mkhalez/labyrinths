package academy.solvers;

import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.interfaces.ControllerToSolve;
import academy.solvers.interfaces.Solver;
import academy.solvers.toolstodispaly.entites.DisplayInConsoleAfterSolve;
import academy.solvers.toolstodispaly.entites.DisplayInFileAfterSolve;
import academy.solvers.toolstodispaly.interfaces.OutputHandlerAfterSolve;
import academy.solvers.toolstosolve.CreatingMazeFromFile;
import academy.solvers.toolstosolve.SolverByAStar;
import academy.solvers.toolstosolve.SolverByDijkstra;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.dto.TypeOfSurfaces;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ControllerToSolveImpl implements ControllerToSolve {
    AppConfigForSolve config;
    private Solver solver;
    private Maze startMaze;
    private OutputHandlerAfterSolve displayer;
    private PathInMaze path;
    private static final String POINT_TXT = ".txt";

    public ControllerToSolveImpl(AppConfigForSolve config) {
        this.config = config;
    }

    @Override
    public boolean validate() {
        final String DIJKSTRA = "dijkstra";
        final String ASTAR = "astar";

        if (config.surface() == null) config = createConfigWithDefaultSurface();

        if (config.fileWithMaze() == null) return false;
        if (!config.fileWithMaze().endsWith(POINT_TXT)) {
            config = createConfigWhichEndsTxtForFile();
        }

        Path fileWithMaze = Path.of(config.fileWithMaze());
        if (!Files.exists(fileWithMaze)) return false;

        startMaze = CreatingMazeFromFile.createMaze(config.fileWithMaze());
        if (startMaze == null) return false;

        switch (config.algorithm()) {
            case DIJKSTRA:
                solver = new SolverByDijkstra(
                        startMaze.adjacencyMatrix(), startMaze.initialRows(), startMaze.initialCols());
                break;
            case ASTAR:
                solver = new SolverByAStar(
                        startMaze.adjacencyMatrix(), startMaze.initialRows(), startMaze.initialCols());
                break;
            default:
                return false;
        }

        if (config.start().x() < 0
                || config.start().x() > startMaze.initialRows() - 1
                || config.start().y() < 0
                || config.start().y() > startMaze.initialCols() - 1
                || config.end().x() < 0
                || config.end().x() > startMaze.initialRows() - 1
                || config.end().y() < 0
                || config.end().y() > startMaze.initialCols() - 1) {
            return false;
        }

        if (config.output() == null) {
            displayer = new DisplayInConsoleAfterSolve();
            return true;
        }

        if (!config.output().endsWith(POINT_TXT)) {
            config = createConfigWhichEndsTxtForOutPut();
        }

        Path fileToSave = Path.of(config.output());

        try {
            creatingFile(fileToSave);

        } catch (IOException e) {
            return false;
        }

        displayer = new DisplayInFileAfterSolve();

        return true;
    }

    public AppConfigForSolve createConfigWithDefaultSurface() {
        return new AppConfigForSolve(
                config.algorithm(),
                config.fileWithMaze(),
                config.start(),
                config.end(),
                config.output(),
                TypeOfSurfaces.ASCII);
    }

    public AppConfigForSolve createConfigWhichEndsTxtForFile() {
        return new AppConfigForSolve(
                config.algorithm(),
                config.fileWithMaze() + POINT_TXT,
                config.start(),
                config.end(),
                config.output(),
                config.surface());
    }

    public AppConfigForSolve createConfigWhichEndsTxtForOutPut() {
        return new AppConfigForSolve(
                config.algorithm(),
                config.fileWithMaze(),
                config.start(),
                config.end(),
                config.output() + POINT_TXT,
                config.surface());
    }

    private void creatingFile(Path fileToSave) throws IOException {
        Path parent = fileToSave.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }

        if (!Files.exists(fileToSave)) {
            Files.createFile(fileToSave);
        }

        Files.newBufferedWriter(fileToSave).close();
    }

    @Override
    public void presentation() {
        displayer.display(startMaze, config, path);
    }

    @Override
    public void solve() {
        path = solver.solve(config.start(), config.end());
    }
}

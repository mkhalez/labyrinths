package academy.solvers;

import academy.generators.appconfig.AppConfigForGenerate;
import academy.tools.entites.dto.Path;
import academy.solvers.toolstodispaly.entites.DisplayInConsoleAfterSolve;
import academy.solvers.toolstodispaly.entites.DisplayInFileAfterSolve;
import academy.solvers.toolstodispaly.interfaces.OutputHandlerAfterSolve;
import academy.solvers.toolstosolve.CreatingMazeFromFile;
import academy.tools.entites.dto.Maze;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.interfaces.ControllerToSolve;
import academy.solvers.interfaces.Solver;
import academy.solvers.toolstosolve.SolverByAStar;
import academy.solvers.toolstosolve.SolverByDijkstra;
import academy.tools.entites.dto.TypeOfSurfaces;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ControllerToSolveImpl implements ControllerToSolve {
    AppConfigForSolve config;
    private Solver solver;
    private Maze startMaze;
    private OutputHandlerAfterSolve displayer;
    private Path path;

    public ControllerToSolveImpl(AppConfigForSolve config) {
        this.config = config;
    }

    @Override
    public boolean validate() {

        if(config.surface() == null)
            config = new AppConfigForSolve(config.algorithm(), config.fileWithMaze(),
                config.start(), config.end(), config.output(), TypeOfSurfaces.ASCII);

        if(!config.fileWithMaze().endsWith(".txt")) {
            config = new AppConfigForSolve(config.algorithm(),
                config.fileWithMaze() + ".txt", config.start(),
                config.end(), config.output(), config.surface());
        }

        File fileWithMaze = new File(config.fileWithMaze());
        if(!fileWithMaze.exists()) return false;

        startMaze = CreatingMazeFromFile.createMaze(config.fileWithMaze());
        if(startMaze == null) return false;

        switch (config.algorithm()) {
            case "dijkstra":
                solver = new SolverByDijkstra(startMaze.adjacencyMatrix(),
                    startMaze.initialRows(), startMaze.initialCols());
                break;
            case "astar":
                solver = new SolverByAStar(startMaze.adjacencyMatrix(),
                    startMaze.initialRows(), startMaze.initialCols());
                break;
            default:
                return false;
        }

        if(config.start().x() < 0 || config.start().x() > startMaze.initialRows() - 1 ||
            config.start().y() < 0 || config.start().y() > startMaze.initialCols() - 1 ||
            config.end().x() < 0 || config.end().x() > startMaze.initialRows() - 1 ||
            config.end().y() < 0 || config.end().y() > startMaze.initialCols() - 1) {
            return false;
        }

        if(config.output() == null) {
            displayer = new DisplayInConsoleAfterSolve();
            return true;
        }

        if(!config.output().endsWith(".txt")) {
            config = new AppConfigForSolve(config.algorithm(), config.fileWithMaze(),
                config.start(), config.end(), config.output() + ".txt", config.surface());
        }

        File fileToSave = new File(config.output());

        if(!fileToSave.exists()) {
            try {
                File parent = fileToSave.getParentFile();
                if (parent != null && !parent.exists()) parent.mkdirs();

                if (!fileToSave.createNewFile()) return false;

            } catch (IOException e) {
                return false;
            }
        }

        try {
            FileWriter writer = new FileWriter(fileToSave, false);
            writer.close();
        } catch (IOException e) {
            return false;
        }

        displayer = new DisplayInFileAfterSolve();

        return true;
//
//
//
//
//        try {
//
//            if(!fileToSave.exists()) {
//                if (fileToSave.createNewFile()) displayer = new DisplayInFileAfterSolve();
//                else return false;
//            }
//            FileWriter writer = new FileWriter(config.output(), false);
//            writer.close();
//            displayer = new DisplayInFileAfterSolve();
//            return true;
//
//        } catch (IOException e) {
//            return false;
//        }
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

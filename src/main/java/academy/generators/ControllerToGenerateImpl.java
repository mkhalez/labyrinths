package academy.generators;

import academy.generators.algoforgenerate.GeneratorByDFS;
import academy.generators.algoforgenerate.GeneratorByPrim;
import academy.generators.algoforgenerate.GeneratorLoopFromTree;
import academy.generators.algoforgenerate.GeneratorLoopFromTreeWithRelief;
import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.interfaces.ControllerToGenerate;
import academy.generators.interfaces.Generator;
import academy.generators.toolstodisplay.interfaces.OutputHandlerAfterGenerate;
import academy.generators.toolstodisplay.enteties.DisplayInConsoleAfterGenerate;
import academy.generators.toolstodisplay.enteties.DisplayInFileAfterGenerate;
import academy.tools.entites.dto.Maze;
import academy.tools.entites.dto.TypeOfSurfaces;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ControllerToGenerateImpl implements ControllerToGenerate {
    private AppConfigForGenerate config;
    private Generator generator;
    private OutputHandlerAfterGenerate displayer;
    private Maze maze;

    public ControllerToGenerateImpl(AppConfigForGenerate config) {
        this.config = config;
    }

    @Override
    public boolean validate() {
        if(config.surface() == null)
            config = new AppConfigForGenerate(config.algorithm(),
                config.width(), config.height(), config.output(), TypeOfSurfaces.ASCII);

        if(config.width() < 1 || config.width() > 75 ||
            config.height() < 1 || config.height() > 75) return false;

        switch (config.algorithm()){
            case "prim":
                generator = new GeneratorByPrim(config.height(), config.width());
                break;
            case "dfs":
                generator = new GeneratorByDFS(config.height(), config.width());
                break;
            case "mazewithloop":
                generator = new GeneratorLoopFromTree(config.height(), config.width());
                break;
            case "mazewithloopandrelief":
                generator = new GeneratorLoopFromTreeWithRelief(config.height(), config.width());
                break;
            default:
                return false;
        }

        if(config.output() == null) {
            displayer = new DisplayInConsoleAfterGenerate();
            return true;
        }

        if(!config.output().endsWith(".txt")) {
            config = new AppConfigForGenerate(config.algorithm(),
                config.width(), config.height(), config.output() + ".txt", config.surface());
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

        displayer = new DisplayInFileAfterGenerate();
        return true;

//        try {
//
//            if(!fileToSave.exists()) {
//                if (fileToSave.createNewFile()) displayer = new DisplayInFileAfterGenerate();
//                else return false;
//            }
//            FileWriter writer = new FileWriter(config.output(), false);
//            writer.close();
//            displayer = new DisplayInFileAfterGenerate();
//            return true;
//
//        } catch (IOException e) {
//            return false;
//        }
    }

    @Override
    public void generate() {
        maze = generator.generate();
    }

    @Override
    public void presentation() {
        displayer.display(maze, config);
    }

}

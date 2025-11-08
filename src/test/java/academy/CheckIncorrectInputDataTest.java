package academy;

import academy.generators.ControllerToGenerateImpl;
import academy.generators.appconfig.AppConfigForGenerate;
import academy.generators.interfaces.ControllerToGenerate;
import academy.solvers.ControllerToSolveImpl;
import academy.solvers.appconfig.AppConfigForSolve;
import academy.solvers.interfaces.ControllerToSolve;
import academy.tools.entites.dto.Point;
import academy.tools.entites.dto.TypeOfSurfaces;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CheckIncorrectInputDataTest {
    @Test
    void GenerateConfigWithIncorrectAlgoritm() {
        // Arrange
        AppConfigForGenerate config = new AppConfigForGenerate("jdsjdjkas",
            1,  2, "geh.txt", TypeOfSurfaces.ASCII);

        // Act
        ControllerToGenerate controller = new ControllerToGenerateImpl(config);
        boolean isRightData = controller.execute();

        // Assert
        assertEquals(isRightData, false);

    }

    @Test
    void GenerateConfigWithIOutOfRangeSizeOfMatrix() {
        // Arrange
        AppConfigForGenerate config = new AppConfigForGenerate("prim",
            100,  200, "geh.txt", TypeOfSurfaces.ASCII);

        // Act
        ControllerToGenerate controller = new ControllerToGenerateImpl(config);
        boolean isRightData = controller.execute();

        // Assert
        assertEquals(isRightData, false);

    }

    @Test
    void SolveConfigWithOutOfRangeSizeOfMatrix() {
        // Arrange
        AppConfigForSolve config = new AppConfigForSolve("astar", null,
            new Point(1, 2), new Point(4, 5), null, TypeOfSurfaces.ASCII);

        // Act
        ControllerToSolve controller = new ControllerToSolveImpl(config);
        boolean isRightData = controller.execute();

        // Assert
        assertEquals(isRightData, false);

    }

    @Test
    void SolveConfigWithIncorrectAlgoritm() {
        // Arrange
        AppConfigForSolve config = new AppConfigForSolve("fdsd", null,
            new Point(1, 2), new Point(4, 5), null, TypeOfSurfaces.ASCII);

        // Act
        ControllerToSolve controller = new ControllerToSolveImpl(config);
        boolean isRightData = controller.execute();

        // Assert
        assertEquals(isRightData, false);

    }

    @Test
    void SolveConfigWithNotExistingMazeFile() {
        // Arrange
        AppConfigForSolve config = new AppConfigForSolve("astar", "bababa",
            new Point(1, 2), new Point(4, 5), null, TypeOfSurfaces.ASCII);

        // Act
        ControllerToSolve controller = new ControllerToSolveImpl(config);
        boolean isRightData = controller.execute();

        // Assert
        assertEquals(isRightData, false);

    }
}

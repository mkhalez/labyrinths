package academy.solvers.appconfig;

import academy.tools.entites.dto.Point;
import academy.tools.entites.dto.TypeOfSurfaces;

public record AppConfigForSolve(String algorithm, String fileWithMaze, Point start, Point end, String output, TypeOfSurfaces surface) {
//    @Override
//    public String toString() {
//        return
//            """
//            algorithm: %s
//            fileWithMaze: %s
//            startX: %d
//            startY: %d
//            endX: %d
//            endY: %d
//            output: %s
//            surface: %s
//            """.formatted(algorithm, fileWithMaze, start.x(), start.y(), end.x(), end.y(), output, surface.getSurface());
//    }
}


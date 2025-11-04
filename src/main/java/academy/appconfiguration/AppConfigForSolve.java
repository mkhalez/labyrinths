package academy.appconfiguration;

import academy.maze.dto.Point;
import java.io.File;

public record AppConfigForSolve(String algorithm, String fileWithMaze, Point start, Point end, String output) {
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
//            """.formatted(algorithm, fileWithMaze, start.x(), start.y(), end.x(), end.y(), output);
//    }
}


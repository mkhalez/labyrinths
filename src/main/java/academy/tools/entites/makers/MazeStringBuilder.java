package academy.tools.entites.makers;

import academy.tools.entites.dto.Maze;
import java.util.function.BiConsumer;

public class MazeStringBuilder {

    public static String buildMazeString(
            Maze maze,
            int rows,
            int cols,
            BiConsumer<Integer, StringBuilder> cellAppender,
            BiConsumer<Integer, StringBuilder> verticalAppender,
            String surface) {

        StringBuilder result = new StringBuilder(surface.repeat(cols * 2 + 1)).append("\n");

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {
                if (j == 0) result.append(surface);
                int index = i * cols + j;
                cellAppender.accept(index, result);

                if (j == cols - 1) {
                    result.append(surface).append("\n");

                    if (i == rows - 1) {
                        result.append(surface.repeat(cols * 2 + 1)).append("\n");
                        continue;
                    }

                    result.append(surface);
                    for (int k = 0, idx = 0; k < cols * 2 - 1; k++) {
                        if ((k & 1) == 1) {
                            result.append(surface);
                            continue;
                        }
                        int upper = i * cols + idx;
                        verticalAppender.accept(upper, result);
                        idx++;
                    }
                    result.append(surface).append("\n");
                }
            }
        }

        return result.toString();
    }
}

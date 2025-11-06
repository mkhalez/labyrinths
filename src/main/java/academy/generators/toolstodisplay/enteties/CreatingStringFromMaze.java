package academy.generators.toolstodisplay.enteties;

import academy.maze.dto.Maze;

public class CreatingStringFromMaze {
    public static String display(Maze maze, String surface, String space) {
        int rows = maze.initialRows();
        int cols = maze.initialCols();
        StringBuilder result = new StringBuilder(surface.repeat(cols * 2 + 1) + "\n");
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                if(j == 0) result.append(surface);
                result.append(space);
                if(j == cols - 1) {
                    result.append(surface).append("\n");

                    if(i == rows - 1) {
                        result.append(surface.repeat(cols * 2 + 1)).append("\n");
                        continue;
                    };

                    result.append(surface);

                    for(int k = 0, indexOfCellToCompare = 0; k < cols * 2 - 1; k++) {
                        if(k % 2 == 1) {
                            result.append(surface);
                            continue;
                        }
                        int upperIndexInMatrix = i * cols + indexOfCellToCompare;
                        int lowerIndexInMatrix = (i + 1) * cols + indexOfCellToCompare;
                        if(maze.adjacencyMatrix()[upperIndexInMatrix][lowerIndexInMatrix] == 1)
                            result.append(space);
                        else result.append(surface);
                        indexOfCellToCompare++;
                    }
                    result.append(surface).append("\n");

                    continue;
                }

                int response = maze.adjacencyMatrix()[i * cols + j][i * cols + j + 1];
                switch (response) {
                    case 0:
                        result.append(surface);
                        break;

                    case 1:
                        result.append(space);
                        break;
                }
            }
        }
        return  result.toString();
    }
}

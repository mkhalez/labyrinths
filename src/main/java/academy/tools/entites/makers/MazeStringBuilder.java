package academy.tools.entites.makers;

import academy.tools.entites.dto.Edge;
import academy.tools.entites.dto.MazeConfigurationForBuilder;

public class MazeStringBuilder {

    private enum CellCode {
        SURFACE,
        SPACE,
        BOOSTER,
        PATH,
        SPACE_EMPTY,
        BARRIER;

        static CellCode fromCode(int code) {
            return switch (code) {
                case 0 -> SURFACE;
                case 1 -> SPACE;
                case 3 -> BOOSTER;
                case 2 -> PATH;
                case 5 -> SPACE_EMPTY;
                case 7 -> BARRIER;
                default -> SPACE;
            };
        }
    }

    public static String create(MazeConfigurationForBuilder mazeConfig) {

        int rows = mazeConfig.maze().initialRows();
        int cols = mazeConfig.maze().initialCols();
        int numberOfStart = mazeConfig.path().vertexOfStart();
        int finishVertex = mazeConfig.path().vertexOfEnd();
        StringBuilder result = new StringBuilder(mazeConfig.surface().repeat(cols * 2 + 1) + "\n");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int numberOfCell = i * cols + j;
                checkSurfaceOfCell(mazeConfig, result, numberOfCell, numberOfStart, finishVertex, j);
                if (j == cols - 1) {
                    result.append(mazeConfig.surface()).append("\n");

                    if (i == rows - 1) {
                        result.append(mazeConfig.surface().repeat(cols * 2 + 1)).append("\n");
                        continue;
                    }

                    lineBetweenRooms(mazeConfig, result, i, rows, cols);

                    continue;
                }
                addBetweenRoomsSpace(mazeConfig, result, numberOfCell);
            }
        }
        return result.toString();
    }

    private static void addBetweenRoomsSpace(
            MazeConfigurationForBuilder mazeConfig, StringBuilder result, int numberOfCell) {
        int afterNumberOfCell = numberOfCell + 1;
        boolean isPath = mazeConfig.path().containsInEdges(new Edge(numberOfCell, afterNumberOfCell));
        if (isPath) {
            result.append(mazeConfig.symbolOfPath());
            return;
        }
        check(
                mazeConfig.maze().adjacencyMatrix()[numberOfCell][afterNumberOfCell],
                result,
                mazeConfig.surface(),
                mazeConfig.space(),
                mazeConfig.booster(),
                mazeConfig.symbolOfPath(),
                mazeConfig.barrier());
    }

    private static void checkSurfaceOfCell(
            MazeConfigurationForBuilder mazeConfig,
            StringBuilder result,
            int numberOfCell,
            int numberOfStart,
            int finishVertex,
            int j) {
        if (j == 0) result.append(mazeConfig.surface());
        if (numberOfCell == numberOfStart) {
            result.append(mazeConfig.startPoint());
        } else if (numberOfCell == finishVertex) {
            result.append(mazeConfig.endPoint());
        } else if (mazeConfig.path().containsInVertexes(numberOfCell)) {
            result.append(mazeConfig.symbolOfPath());
        } else {
            result.append(mazeConfig.space());
        }
    }

    private static void lineBetweenRooms(
            MazeConfigurationForBuilder mazeConfig, StringBuilder result, int i, int rows, int cols) {
        result.append(mazeConfig.surface());

        for (int k = 0, indexOfCellToCompare = 0; k < cols * 2 - 1; k++) {
            if ((k & 1) == 1) {
                result.append(mazeConfig.surface());
                continue;
            }

            int upperIndexInMatrix = i * cols + indexOfCellToCompare;
            int lowerIndexInMatrix = (i + 1) * cols + indexOfCellToCompare;
            indexOfCellToCompare++;

            int responce = mazeConfig.maze().adjacencyMatrix()[upperIndexInMatrix][lowerIndexInMatrix];
            if (mazeConfig.path().containsInEdges(new Edge(upperIndexInMatrix, lowerIndexInMatrix))) {
                result.append(mazeConfig.symbolOfPath());

            } else {
                check(
                        responce,
                        result,
                        mazeConfig.surface(),
                        mazeConfig.space(),
                        mazeConfig.booster(),
                        mazeConfig.symbolOfPath(),
                        mazeConfig.barrier());
            }
        }
        result.append(mazeConfig.surface()).append("\n");
    }

    private static void check(
            int response,
            StringBuilder result,
            String surface,
            String space,
            String booster,
            String symbolOfPath,
            String barrier) {
        switch (CellCode.fromCode(response)) {
            case SURFACE:
                result.append(surface);
                break;
            case SPACE:
            case SPACE_EMPTY:
                result.append(space);
                break;
            case BOOSTER:
                result.append(booster);
                break;
            case PATH:
                result.append(symbolOfPath);
                break;
            case BARRIER:
                result.append(barrier);
                break;
            default:
                result.append(space);
        }
    }
}

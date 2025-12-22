package academy.tools.entites.dto;

public record MazeConfigurationForBuilder(
        Maze maze,
        PathInMaze path,
        String surface,
        String space,
        String startPoint,
        String endPoint,
        String symbolOfPath,
        String booster,
        String barrier) {}

package academy.solvers.interfaces;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;

public interface Solver {
    Path solve(Point start, Point end);
}

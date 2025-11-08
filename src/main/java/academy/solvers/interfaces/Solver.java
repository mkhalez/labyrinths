package academy.solvers.interfaces;

import academy.tools.entites.dto.PathInMaze;
import academy.tools.entites.dto.Point;

public interface Solver {
    PathInMaze solve(Point start, Point end);
}

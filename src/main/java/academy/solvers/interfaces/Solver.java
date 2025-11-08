package academy.solvers.interfaces;

import academy.tools.entites.dto.Path;
import academy.tools.entites.dto.Point;

public interface Solver {
    Path solve(Point start, Point end);
}

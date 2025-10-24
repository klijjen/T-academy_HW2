package academy.maze.solver;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AStarSolverTest {
    private final Solver solver = Solver.createAStarSolver();

    @Test
    @DisplayName("Должен найти один из кратчайших путей в лабиринте 3x3")
    void shouldFindOneOfShortestPathsIn3x3Maze() {
        Maze maze = new Maze(new CellType[][]{
            {CellType.PATH, CellType.PATH, CellType.PATH}, // "   "
            {CellType.PATH, CellType.WALL, CellType.PATH}, // " # "
            {CellType.PATH, CellType.PATH, CellType.PATH}  // "   "
        });

        Point start = new Point(0, 0);
        Point end = new Point(2, 2);

        Path path = solver.solve(maze, start, end);

        assertFalse(path.isEmpty(), "Путь должен быть найден");

        assertEquals(5, path.length(), "Длина кратчайшего пути должна быть 5");

    }

    @Test
    @DisplayName("Должен найти единственный возможный путь в лабиринте с одним маршрутом")
    void shouldFindOnlyPossiblePathInSingleRouteMaze() {
        Maze maze = new Maze(new CellType[][]{
            {CellType.PATH, CellType.WALL, CellType.PATH, CellType.PATH, CellType.PATH}, // " #   "
            {CellType.PATH, CellType.WALL, CellType.PATH, CellType.WALL, CellType.PATH}, // " # # "
            {CellType.PATH, CellType.PATH, CellType.PATH, CellType.WALL, CellType.PATH}, // "   # "
            {CellType.PATH, CellType.WALL, CellType.WALL, CellType.WALL, CellType.PATH}, // " ### "
            {CellType.PATH, CellType.PATH, CellType.PATH, CellType.PATH, CellType.PATH} // "     "
        });

        Point start = new Point(0, 0);
        Point end = new Point(4, 4);

        Path expectedPath = new Path(new Point[]{
            new Point(0, 0),
            new Point(1, 0),
            new Point(2, 0),
            new Point(3, 0),
            new Point(4, 0),
            new Point(4, 1),
            new Point(4, 2),
            new Point(4, 3),
            new Point(4, 4)
        });

        Path actualPath = solver.solve(maze, start, end);

        assertFalse(actualPath.isEmpty(), "Путь должен быть найден");
        assertEquals(expectedPath, actualPath, "Должен быть найден единственный возможный путь");
    }

    @Test
    @DisplayName("Должен вернуть пустой путь для непроходимого лабиринта")
    void shouldReturnEmptyPathForImpassableMaze() {
        Maze maze = new Maze(new CellType[][]{
            {CellType.PATH, CellType.PATH, CellType.PATH, CellType.PATH, CellType.WALL, CellType.WALL, CellType.WALL}, // "    ###"
            {CellType.PATH, CellType.PATH, CellType.PATH, CellType.PATH, CellType.WALL, CellType.PATH, CellType.WALL}, // "    # #",
            {CellType.PATH, CellType.PATH, CellType.PATH, CellType.PATH, CellType.WALL, CellType.PATH, CellType.WALL}, // "    # #",
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL, CellType.PATH, CellType.WALL}, // "##### #",
            {CellType.PATH, CellType.PATH, CellType.PATH, CellType.PATH, CellType.PATH, CellType.PATH, CellType.WALL}, // "      #",
            {CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL, CellType.WALL} // "#######"
        });

        Point start = new Point(0, 0);
        Point end = new Point(5, 4);

        Path path = solver.solve(maze, start, end);

        assertTrue(path.isEmpty(), "Путь должен быть пустым для непроходимого лабиринта");
    }
}

package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class MazeCheckerTest {
    @Test
    void testMazeConnected_true() {
        Maze maze = new Maze(3 + 2, 3 + 2);
        Utils.createStartAndEnd(maze);

        maze.setCell(1, 2, CellType.PATH);
        maze.setCell(2, 2, CellType.PATH);
        maze.setCell(2, 3, CellType.PATH);

        assertTrue(MazeChecker.isMazeConnected(maze));
    }

    @Test
    void testMazeConnected_false() {
        Maze maze = new Maze(3 + 2, 3 + 2);
        Utils.createStartAndEnd(maze);

        maze.setCell(1, 2, CellType.WALL);
        maze.setCell(2, 1, CellType.WALL);

        assertFalse(MazeChecker.isMazeConnected(maze));
    }

    @Test
    void testMazeChecker_noStart() {
        Maze maze = new Maze(3 + 2, 3 + 2);
        assertThrows(AssertionError.class, () -> MazeChecker.isMazeConnected(maze));
    }
}

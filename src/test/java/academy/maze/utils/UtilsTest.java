package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class UtilsTest {

    @Test
    void testValidateDimensions_valid() {
        assertDoesNotThrow(() -> Utils.validateDimensions(3, 3));
    }

    @Test
    void testValidateDimensions_invalidEven() {
        assertThrows(IllegalArgumentException.class, () -> Utils.validateDimensions(4, 3));
        assertThrows(IllegalArgumentException.class, () -> Utils.validateDimensions(3, 4));
    }

    @Test
    void testValidateDimensions_invalidZero() {
        assertThrows(IllegalArgumentException.class, () -> Utils.validateDimensions(0, 3));
        assertThrows(IllegalArgumentException.class, () -> Utils.validateDimensions(3, 0));
    }

    @Test
    void testCreateStartAndEnd() {
        Maze maze = new Maze(5, 5);
        Utils.createStartAndEnd(maze);

        assertEquals(CellType.START, maze.getCell(1, 1));
        assertEquals(CellType.END, maze.getCell(3, 3));
    }
}

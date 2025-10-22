package academy.maze.generator;

import academy.maze.dto.Maze;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static academy.maze.utils.MazeChecker.isMazeConnected;
import static academy.maze.utils.MazeUtils.printMaze;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PrimGeneratorTest {
    private final Generator generator = new Generator(new PrimGenerator());

    @Test
    @DisplayName("Должен создать лабиринт с корректными размерами")
    void shouldGenerateMazeWithCorrectDimensions() {
        int width = 11;
        int height = 11;

        Maze maze = generator.generate(11, 11);

        assertNotNull(maze);
        assertEquals(width, maze.width());
        assertEquals(height, maze.height());
    }

    @Test
    @DisplayName("Должен создать связанный лабиринт")
    void shouldGenerateConnectedMaze() {
        int width = 11;
        int height = 11;

        Maze maze = generator.generate(width, height);

        printMaze(maze);

        assertTrue(isMazeConnected(maze));
    }
}

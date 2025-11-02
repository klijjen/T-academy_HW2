package academy.maze.generator;

import academy.maze.dto.Maze;
import academy.maze.utils.MazeChecker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GeneratorTest {

    @Test
    void testDFSGeneratorCreatesMazeWithCorrectSize() {
        Generator generator = Generator.createGenerator("dfs");
        Maze maze = generator.generate(11, 11);
        assertEquals(11, maze.width());
        assertEquals(11, maze.height());
    }

    @Test
    void testPrimGeneratorCreatesMazeWithCorrectSize() {
        Generator generator = Generator.createGenerator("prim");
        Maze maze = generator.generate(11, 11);
        assertEquals(11, maze.width());
        assertEquals(11, maze.height());
    }

    @Test
    void testWilsonGeneratorCreatesMazeWithCorrectSize() {
        Generator generator = Generator.createGenerator("wilson");
        Maze maze = generator.generate(11, 11);
        assertEquals(11, maze.width());
        assertEquals(11, maze.height());
    }

    @Test
    void testGeneratedMazeHasStartAndEnd() {
        Generator generator = Generator.createGenerator("dfs");
        Maze maze = generator.generate(11, 11);

        assertNotNull(maze.getCell(1, 1));
        assertEquals("START", maze.getCell(1, 1).name());

        int endX = maze.width() - 2;
        int endY = maze.height() - 2;
        assertNotNull(maze.getCell(endX, endY));
        assertEquals("END", maze.getCell(endX, endY).name());
    }

    @Test
    void testGeneratedMazeIsConnectedDFS() {
        Generator generator = Generator.createGenerator("dfs");
        Maze maze = generator.generate(11, 11);

        assertTrue(MazeChecker.isMazeConnected(maze));
    }

    @Test
    void testGeneratedMazeIsConnectedPrim() {
        Generator generator = Generator.createGenerator("prim");
        Maze maze = generator.generate(11, 11);

        assertTrue(MazeChecker.isMazeConnected(maze));
    }

    @Test
    void testGeneratedMazeIsConnectedWilson() {
        Generator generator = Generator.createGenerator("wilson");
        Maze maze = generator.generate(11, 11);

        assertTrue(MazeChecker.isMazeConnected(maze));
    }

    @Test
    void testUnsupportedAlgorithmThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> Generator.createGenerator("unknown"));

        assertTrue(exception.getMessage().contains("Unknown algorithm"));
    }

    @Test
    void testEvenMazeDimensionsThrowException() {
        Generator generator = Generator.createGenerator("dfs");

        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> generator.generate(10, 11));
        assertTrue(exception.getMessage().contains("Maze dimensions must be odd numbers"));

        exception = assertThrows(IllegalArgumentException.class,
            () -> generator.generate(11, 10));
        assertTrue(exception.getMessage().contains("Maze dimensions must be odd numbers"));
    }

    @Test
    void testTooSmallMazeThrowsException() {
        Generator generator = Generator.createGenerator("dfs");

        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> generator.generate(0, 0));
        assertTrue(exception.getMessage().contains("Maze dimensions must be >= 1"));
    }
}

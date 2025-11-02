package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import org.junit.jupiter.api.*;
import java.io.File;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class MazeFileManagerTest {

    private static final String TEST_FILE = "test_maze.txt";

    @AfterEach
    void cleanup() {
        new File(TEST_FILE).delete();
    }

    @Test
    void testSaveAndLoadMaze() throws IOException {
        Maze maze = new Maze(5, 5);
        Utils.createStartAndEnd(maze);

        MazeFileManager.saveMaze(maze, TEST_FILE, false);
        Maze loaded = MazeFileManager.loadMaze(TEST_FILE);

        MazeOutputService.outputMaze(maze, false);
        assertEquals(maze.width(), loaded.width());
        assertEquals(maze.height(), loaded.height());
        assertEquals(CellType.START, loaded.getCell(1, 1));
        assertEquals(CellType.END, loaded.getCell(3, 3));
    }

    @Test
    void testLoadMaze_fileNotFound() {
        assertThrows(IOException.class, () -> MazeFileManager.loadMaze("non_existing_file.txt"));
    }
}

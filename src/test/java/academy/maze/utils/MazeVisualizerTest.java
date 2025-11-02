package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MazeVisualizerTest {

    @Test
    void testCreateSolutionMaze_withPath() {
        Maze maze = new Maze(5, 5);
        Utils.createStartAndEnd(maze);

        Point[] points = {
            new Point(1, 1),
            new Point(2, 1),
            new Point(3, 1),
            new Point(3, 3)
        };
        Path path = new Path(points);


        MazeVisualizer visualizer = new MazeVisualizer(false);
        Maze solutionMaze = visualizer.createSolutionMaze(maze, path);

        assertEquals(CellType.SOLUTION_PATH, solutionMaze.getCell(2, 1));
        assertEquals(CellType.SOLUTION_PATH, solutionMaze.getCell(3, 1));
    }

    @Test
    void testCreateSolutionMaze_emptyPath() {
        Maze maze = new Maze(5, 5);
        Utils.createStartAndEnd(maze);

        MazeVisualizer visualizer = new MazeVisualizer(false);
        Maze solutionMaze = visualizer.createSolutionMaze(maze, Path.empty());

        assertEquals(CellType.START, solutionMaze.getCell(1, 1));
        assertEquals(CellType.END, solutionMaze.getCell(3, 3));
    }
}

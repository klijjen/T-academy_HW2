package academy.maze.generator;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import static academy.maze.dto.Point.createPoint;
import static academy.maze.dto.Point.halfOfVal;
import static academy.maze.dto.Point.sumOfVal;

public class DFSGenerator implements Generator {
    private static final Random random = new Random();

    @Override
    public Maze generate(int width, int height) {
        Generator.validateDimensions(width, height);

        Maze maze = new Maze(width, height);
        int startX = 1;
        int startY = 1;

        DFS(maze, createPoint(startX, startY), random);

        createEntranceAndExit(maze);

        return maze;
    }

    private void DFS(Maze maze, Point point, Random random) {
        maze.setCell(point.x(), point.y(), CellType.PATH);
        List<Point> neighbors = getUnvisitedNeighbors(point, maze);
        Collections.shuffle(neighbors, random);

        for (Point neighbor : neighbors) {
            if (maze.getCell(neighbor) == CellType.WALL) {
                Point wall = halfOfVal(sumOfVal(point, neighbor));
                maze.setCell(wall.x(), wall.y(), CellType.PATH);

                DFS(maze, neighbor, random);
            }
        }
    }

    private List<Point> getUnvisitedNeighbors(Point point, Maze maze) {
        List<Point> neighbors = new ArrayList<>();
        for (Point dir : DIRECTIONS) {
            Point neighbor = sumOfVal(point, dir);
            if (maze.isValidPosition(neighbor) && maze.getCell(neighbor) == CellType.WALL) {
                neighbors.add(neighbor);
            }
        }
        return neighbors;
    }

}

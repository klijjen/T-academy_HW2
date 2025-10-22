package academy.maze.generator;

import academy.maze.dto.CellType;
import academy.maze.dto.Direction;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import static academy.maze.dto.Point.createPoint;
import static academy.maze.dto.Point.halfOfVal;
import static academy.maze.dto.Point.sumOfVal;
import static academy.maze.utils.MazeUtils.createStartAndEnd;
import static academy.maze.utils.MazeUtils.validateDimensions;

public class DFSGenerator implements GeneratorStrategy {

    @Override
    public Maze generate(int width, int height) {
        validateDimensions(width, height);

        Maze maze = new Maze(width, height);
        Point start = createPoint(1, 1);

        DFS(maze, start, random);

        createStartAndEnd(maze);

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
        for (Direction dir : getDirections()) {
            Point neighbor = sumOfVal(point, dir.toPoint());
            if (maze.isValidPosition(neighbor) && maze.getCell(neighbor) == CellType.WALL) {
                neighbors.add(neighbor);
            }
        }
        return neighbors;
    }

}

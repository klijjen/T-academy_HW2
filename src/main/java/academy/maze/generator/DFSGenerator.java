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
    private static final Point[] DIRECTIONS = {
        new Point(0, -2), // вверх
        new Point(0, 2), // вниз
        new Point(-2, 0), // влево
        new Point(2, 0) // вправо
    };

    private static final Random random = new Random();

    @Override
    public Maze generate(int width, int height) {
        validateDimensions(width, height);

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

    private void createEntranceAndExit(Maze maze) {
        maze.setCell(1, 0, CellType.PATH);
        maze.setCell(1, 1, CellType.PATH);

        int exitX = maze.width() - 2;
        int exitY = maze.height() - 1;
        if (exitX > 0 && exitY > 0) {
            maze.setCell(exitX, exitY, CellType.PATH);
            maze.setCell(exitX, exitY - 1, CellType.PATH);
        }
    }

    private void validateDimensions(int width, int height) {
        if (width < 3 || height < 3) {
            throw new IllegalArgumentException("Размеры лабиринта должны быть не менее 3 на 3");
        }
        if (width % 2 == 0 || height % 2 == 0) {
            throw new IllegalArgumentException("Размеры лабиринта должны быть нечетными");
        }
    }

    public static void printMaze(Maze maze) {
        for (int y = 0; y < maze.height(); y++) {
            for (int x = 0; x < maze.width(); x++) {
                CellType cell = maze.getCell(x, y);
                System.out.print(cell.getSymbol() + cell.getSymbol());
            }
            System.out.println();
        }
    }
}

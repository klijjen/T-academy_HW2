package academy.maze.generator;

import academy.maze.dto.CellType;
import academy.maze.dto.Direction;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.List;
import static academy.maze.dto.Point.createPoint;
import static academy.maze.dto.Point.sumOfVal;
import static academy.maze.dto.Point.sumOfValAndHalf;
import static academy.maze.utils.MazeUtils.createStartAndEnd;
import static academy.maze.utils.MazeUtils.validateDimensions;

public class PrimGenerator implements GeneratorStrategy {

    @Override
    public Maze generate(int width, int height) {
        validateDimensions(width, height);

        Maze maze = new Maze(width, height);

        Point start = createPoint(1, 1);
        maze.setCell(start.x(), start.y(), CellType.PATH);

        List<Edge> frontiers = new ArrayList<>();
        addFrontiers(start, maze, frontiers);

        while (!frontiers.isEmpty()) {
            Edge edge = frontiers.remove(random.nextInt(frontiers.size()));
            Point cell = edge.cell();
            Point wall = edge.wall();

            if (maze.isValidPosition(cell) && maze.getCell(cell.x(), cell.y()) == CellType.WALL) {

                maze.setCell(wall.x(), wall.y(), CellType.PATH);
                maze.setCell(cell.x(), cell.y(), CellType.PATH);

                addFrontiers(cell, maze, frontiers);
            }
        }

        createStartAndEnd(maze);

        return maze;
    }

    private void addFrontiers(Point point, Maze maze, List<Edge> frontiers) {
        for (Direction dir : getDirections()) {
            Point cell = sumOfVal(point, dir.toPoint());
            Point wall = sumOfValAndHalf(point, dir.toPoint());

            if (maze.isValidPosition(cell) &&
                maze.getCell(cell.x(), cell.y()) == CellType.WALL) {
                frontiers.add(new Edge(cell, wall));
            }
        }
    }

    private record Edge(Point cell, Point wall) {}
}

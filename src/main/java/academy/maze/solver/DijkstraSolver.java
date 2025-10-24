package academy.maze.solver;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import static academy.maze.dto.Point.sumOfVal;

public class DijkstraSolver implements SolverStrategy {
    @Override
    public Path solve(Maze maze, Point start, Point end) {
        if (!maze.isValidPosition(start)) {
            throw new IllegalArgumentException("Стартовая точка находится вне лабиринта");
        }
        if (!maze.isValidPosition(end)) {
            throw new IllegalArgumentException("Конечная точка находится вне лабиринта");
        }

        if (!maze.getCell(start.x(), start.y()).isPassable() ||
            !maze.getCell(end.x(), end.y()).isPassable()) {
            return Path.empty();
        }

        if (start.equals(end)) {
            return new Path(List.of(start));
        }

        Map<Point, Integer> distances = new HashMap<>();
        Map<Point, Point> previous = new HashMap<>();
        PriorityQueue<Point> queue = new PriorityQueue<>(Comparator.comparingDouble(x -> distances.getOrDefault(x, Integer.MAX_VALUE)));

        distances.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            Point point = queue.poll();
            int curDistance = distances.get(point);

            if (curDistance > distances.get(point)) {
                continue;
            }

            if (point.equals(end)) {
                break;
            }

            for (Point neighbor : getNeighbors(point, maze)) {
                int cost = 1;
                int newDistance = curDistance + cost;

                if (newDistance < distances.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, point);
                    queue.add(neighbor);
                }
            }
        }

        return buildPath(previous, start, end);
    }

    private List<Point> getNeighbors(Point point, Maze maze) {
        List<Point> neighbors = new ArrayList<>();

        for (Direction dir : Direction.values()) {
            Point neighbor = sumOfVal(point, dir.toPoint());
            if (isValidNeighbor(neighbor, maze)) {
                neighbors.add(neighbor);
            }
        }

        return neighbors;
    }

    private boolean isValidNeighbor(Point neighbor, Maze maze) {
        return maze.isValidPosition(neighbor) && maze.getCell(neighbor).isPassable();
    }

    private Path buildPath(Map<Point, Point> previous, Point start, Point end) {
        if (!previous.containsKey(end)) {
            return Path.empty();
        }

        List<Point> pathPoints = new ArrayList<>();
        Point current = end;

        while (current != null) {
            pathPoints.add(current);
            current = previous.get(current);
        }
        Collections.reverse(pathPoints);

        if (!pathPoints.getFirst().equals(start)) {
            return Path.empty();
        }

        return new Path(pathPoints);
    }
}

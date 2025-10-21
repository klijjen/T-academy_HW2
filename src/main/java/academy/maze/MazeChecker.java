package academy.maze;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.Queue;
import static academy.maze.dto.Point.createPoint;
import static academy.maze.dto.Point.sumOfVal;

public class MazeChecker {
    public static boolean isMazeConnected(Maze maze) {
        boolean[][] visited = new boolean[maze.width()][maze.height()];
        Queue<Point> queue = new java.util.LinkedList<>();

        Point start = new Point(1, 1);
        queue.add(start);
        visited[1][1] = true;

        int exitX = maze.width() - 2;
        int exitY = maze.height() - 2;

        while (!queue.isEmpty()) {
            Point point = queue.poll();

            if (point.x() == exitX && point.y() == exitY) {
                return true;
            }

            Point[] directions = {createPoint(0, -1), createPoint(0, 1), createPoint(-1, 0), createPoint(1, 0)};

            for (Point dir : directions) {
                Point neighbor = sumOfVal(point, dir);

                if (maze.isValidPosition(neighbor) && !visited[neighbor.x()][neighbor.y()] && maze.getCell(neighbor) != CellType.WALL) {
                    visited[neighbor.x()][neighbor.y()] = true;
                    queue.add(neighbor);
                }
            }
        }

        return false;
    }

}

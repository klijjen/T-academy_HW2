package academy.maze.solver;

import academy.maze.dto.Maze;
import academy.maze.dto.Node;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import static academy.maze.dto.Point.sumOfVal;

public class AStarSolver implements SolverStrategy {
    @Override
    public Path solve(Maze maze, Point start, Point end) {
        validStartAndEnd(start, end, maze);

        if (!maze.getCell(start.x(), start.y()).isPassable() ||
            !maze.getCell(end.x(), end.y()).isPassable()) {
            return Path.empty();
        }

        PriorityQueue<Node> openSet = new PriorityQueue<>();
        Map<Point, Node> allNodes = new HashMap<>();;
        Node startNode = new Node(start, null, 0, start.manhattanDistanceTo(end));
        openSet.add(startNode);
        allNodes.put(start, startNode);

        while (!openSet.isEmpty()) {
            Node node = openSet.poll();

            if (node.point().equals(end)) {
                return reconstructPath(node);
            }

            for (Point neighbor : getNeighbors(node.point(), maze)) {
                double cost = node.gCost() + 1;

                Node neighborNode = allNodes.get(neighbor);
                if (neighborNode == null) {
                    Node newNode = new Node(neighbor, node, cost, neighbor.manhattanDistanceTo(end));
                    openSet.add(newNode);
                    allNodes.put(neighbor, newNode);
                }
                else if (cost < neighborNode.gCost()) {
                    Node updatedNode = new Node(neighbor, node, cost, neighborNode.hCost());

                    openSet.remove(neighborNode);
                    openSet.add(updatedNode);
                    allNodes.put(neighbor, updatedNode);
                }
            }
        }

        return Path.empty();
    }

    private List<Point> getNeighbors(Point point, Maze maze) {
        List<Point> neighbors = new ArrayList<>();

        for (Direction dir : Direction.values()) {
            Point neighbor = sumOfVal(point, dir.toPoint());
            if (maze.isValidPosition(neighbor) && maze.getCell(neighbor.x(), neighbor.y()).isPassable()) {
                neighbors.add(neighbor);
            }
        }

        return neighbors;
    }

    private Path reconstructPath(Node endNode) {
        List<Point> path = new ArrayList<>();
        Node node = endNode;

        while (node != null) {
            path.addFirst(node.point());
            node = node.parent();
        }

        return new Path(path);
    }

}

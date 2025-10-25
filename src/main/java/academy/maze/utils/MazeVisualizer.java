package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import static academy.maze.dto.Maze.copy;

public class MazeVisualizer {
    private final boolean useUnicode;

    public MazeVisualizer(boolean useUnicode) {
        this.useUnicode = useUnicode;
    }

    public void displayMaze(Maze maze, Path path) {
        Maze displayMaze = copy(maze);

        if (!path.isEmpty()) {
            for (Point point : path.points()) {
                CellType current = maze.getCell(point);
                if (current != CellType.START && current != CellType.END) {
                    displayMaze.setCell(point, CellType.SOLUTION_PATH);
                }
            }
        }

        printMaze(maze);
    }

    public void printMaze(Maze maze) {
        for (int y = 0; y < maze.height(); y++) {
            for (int x = 0; x < maze.width(); x++) {
                CellType cell = maze.getCell(x, y);
                System.out.print(getSymbol(cell) +getSymbol(cell));
            }
            System.out.println();
        }
    }

    private String getSymbol(CellType cellType) {
        if (useUnicode) {
            return switch (cellType) {
                case WALL -> "█";
                case PATH -> " ";
                case START -> "🚩";
                case END -> "🏁";
                case SOLUTION_PATH -> "·";
                case SAND -> null;
                case COIN -> null;
            };
        }
        else {
            return cellType.getSymbol();
        }
    }
}

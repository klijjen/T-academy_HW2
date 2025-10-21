package academy.maze.generator;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.Random;

/** Генератор лабиринта */
public interface Generator {

    /**
     * Генерирует лабиринт.
     *
     * @param width ширина лабиринта.
     * @param height высота лабиринта.
     * @return лабиринт
     * @throws IllegalArgumentException если невозможно сгенерировать лабиринт.
     */
    Maze generate(int width, int height);

    static final Random random = new Random();
    Point[] DIRECTIONS = {
        new Point(0, -2), // вверх
        new Point(0, 2), // вниз
        new Point(-2, 0), // влево
        new Point(2, 0) // вправо
    };

    static void printMaze(Maze maze) {
        for (int y = 0; y < maze.height(); y++) {
            for (int x = 0; x < maze.width(); x++) {
                CellType cell = maze.getCell(x, y);
                System.out.print(cell.getSymbol() + cell.getSymbol());
            }
            System.out.println();
        }
    }

    default void createEntranceAndExit(Maze maze) {
        maze.setCell(1, 1, CellType.START);

        int exitX = maze.width() - 2;
        int exitY = maze.height() - 1;
        if (exitX > 0 && exitY > 0) {
            maze.setCell(exitX, exitY - 1, CellType.END);
        }
    }

    static void validateDimensions(int width, int height) {
        if (width < 3 || height < 3) {
            throw new IllegalArgumentException("Размеры лабиринта должны быть не менее 3 на 3");
        }
        if (width % 2 == 0 || height % 2 == 0) {
            throw new IllegalArgumentException("Размеры лабиринта должны быть нечетными");
        }
    }
}

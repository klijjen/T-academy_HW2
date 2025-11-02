package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;

import static academy.maze.dto.Maze.copy;
import static academy.maze.utils.Utils.createStartAndEnd;

/**
 * Визуализатор лабиринтов. Преобразует лабиринты в строковое представление.
 * Поддерживает как ASCII, так и Unicode символы для отображения.
 */
public class MazeVisualizer {
    private final boolean useUnicode;

    /**
     * Создает визуализатор с указанными настройками.
     *
     * @param useUnicode использовать Unicode символы для отображения
     */
    public MazeVisualizer(boolean useUnicode) {
        this.useUnicode = useUnicode;
    }

    /**
     * Возвращает строковое представление лабиринта.
     * Преобразует лабиринт в текстовую строку для отображения или сохранения.
     *
     * @param maze лабиринт для визуализации
     * @return строковое представление лабиринта
     */
    public String visualize(Maze maze) {
        return visualize(maze, Path.empty());
    }

    /**
     * Возвращает строковое представление лабиринта с решением.
     * Преобразует лабиринт с путем решения в текстовую строку для отображения или сохранения.
     *
     * @param maze лабиринт для визуализации
     * @param path путь решения для отображения
     * @return строковое представление лабиринта с решением
     */
    public String visualize(Maze maze, Path path) {
        Maze displayMaze = createSolutionMaze(maze, path);
        StringBuilder sb = new StringBuilder();

        for (int y = 0; y < displayMaze.height(); y++) {
            for (int x = 0; x < displayMaze.width(); x++) {
                sb.append(getSymbol(displayMaze.getCell(x, y)));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Создает копию лабиринта с визуализацией пути решения.
     * Для маленьких лабиринтов (3x3 и меньше) устанавливает центральную точку как путь.
     * Для больших лабиринтов отображает полный путь решения с выделением начальной и конечной точек.
     *
     * @param maze исходный лабиринт
     * @param path путь решения для визуализации
     * @return лабиринт с отображением пути решения
     */
    public Maze createSolutionMaze(Maze maze, Path path) {
        Maze solutionMaze = copy(maze);

        if (maze.width() <= 3 && maze.height() <= 3) {
            solutionMaze.setCell(1, 1, CellType.PATH);
            return solutionMaze;
        }

        if (!path.isEmpty()) {
            Point start = path.getStart();
            Point end = path.getEnd();

            createStartAndEnd(maze, start, end);

            for (Point point : path.points()) {
                CellType current = maze.getCell(point);
                if (current != CellType.START && current != CellType.END) {
                    solutionMaze.setCell(point, CellType.SOLUTION_PATH);
                }
            }
        }

        return solutionMaze;
    }

    /**
     * Возвращает символ для отображения типа ячейки.
     * В зависимости от настроек использует либо Unicode символы, либо ASCII символы.
     *
     * @param cellType тип ячейки
     * @return символ для отображения
     * @throws IllegalStateException если для типа ячейки не определен символ отображения
     */
    private String getSymbol(CellType cellType) {
        if (useUnicode) {
            return switch (cellType) {
                case WALL -> "⬛";
                case PATH -> "⬜";
                case START -> "🚩";
                case END -> "🏁";
                case SOLUTION_PATH -> "💎";
                case SAND -> null;
                case COIN -> null;
            };
        }
        else {
            return cellType.getSymbol();
        }
    }
}

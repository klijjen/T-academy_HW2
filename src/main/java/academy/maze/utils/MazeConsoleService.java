package academy.maze.utils;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;

/**
 * Сервис для вывода лабиринтов в консоль.
 * Предоставляет методы для отображения лабиринтов и их решений в стандартный вывод.
 */
public class MazeConsoleService {
    private final MazeVisualizer visualizer;

    /**
     * Создает сервис вывода в консоль с указанными настройками.
     *
     * @param useUnicode использовать Unicode символы для отображения
     */
    public MazeConsoleService(boolean useUnicode) {
        this.visualizer = new MazeVisualizer(useUnicode);
    }

    /**
     * Отображает лабиринт в консоли.
     * Выводит текстовое представление лабиринта в стандартный вывод.
     *
     * @param maze лабиринт для отображения
     */
    public void display(Maze maze) {
        System.out.print(visualizer.visualize(maze));
    }

    /**
     * Отображает лабиринт с решением в консоли.
     * Выводит текстовое представление лабиринта с визуализацией пути решения в стандартный вывод.
     *
     * @param maze лабиринт для отображения
     * @param solution путь решения для визуализации
     */
    public void displayWithSolution(Maze maze, Path solution) {
        System.out.print(visualizer.visualize(maze, solution));
    }
}

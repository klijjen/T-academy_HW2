package academy.maze.utils;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;

/**
 * Сервис для вывода лабиринтов в консоль или файл.
 * Предоставляет гибкий интерфейс для отображения и сохранения лабиринтов и их решений.
 */
public class MazeOutputService {
    private final boolean useUnicode;
    private final MazeVisualizer visualizer;

    /**
     * Создает сервис вывода с указанными настройками.
     *
     * @param useUnicode использовать Unicode символы для отображения
     */
    public MazeOutputService(boolean useUnicode) {
        this.useUnicode = useUnicode;
        this.visualizer = new MazeVisualizer(useUnicode);
    }

    /**
     * Выводит лабиринт в консоль или сохраняет в файл.
     *
     * @param maze лабиринт для вывода
     * @param outputFile путь к файлу для сохранения (null для вывода в консоль)
     */
    public void outputMaze(Maze maze, String outputFile) {
        if (outputFile != null) {
            MazeFileManager.saveMaze(maze, outputFile, useUnicode);
        } else {
            new MazeVisualizer(useUnicode).displayMaze(maze);
        }
    }

    /**
     * Выводит лабиринт с решением в консоль или сохраняет в файл.
     *
     * @param maze лабиринт для вывода
     * @param solution путь решения для отображения
     * @param outputFile путь к файлу для сохранения (null для вывода в консоль)
     */
    public void outputMazeWithSolution(Maze maze, Path solution, String outputFile) {
        if (outputFile != null) {
            MazeFileManager.saveSolution(maze, solution, outputFile, useUnicode);
        } else {
            new MazeVisualizer(useUnicode).displayMaze(maze, solution);
        }
    }

    /**
     * Выводит лабиринт в консоль или сохраняет в файл (статический метод).
     *
     * @param maze лабиринт для вывода
     * @param useUnicode использовать Unicode символы
     * @param outputFile путь к файлу для сохранения (null для вывода в консоль)
     */
    public static void outputMaze(Maze maze, boolean useUnicode, String outputFile) {
        new MazeOutputService(useUnicode).outputMaze(maze, outputFile);
    }

    /**
     * Выводит лабиринт с решением в консоль или сохраняет в файл (статический метод).
     *
     * @param maze лабиринт для вывода
     * @param solution путь решения для отображения
     * @param useUnicode использовать Unicode символы
     * @param outputFile путь к файлу для сохранения (null для вывода в консоль)
     */
    public static void outputMazeWithSolution(Maze maze, Path solution, boolean useUnicode, String outputFile) {
        new MazeOutputService(useUnicode).outputMazeWithSolution(maze, solution, outputFile);
    }

    /**
     * Отображает лабиринт в консоли (статический метод).
     *
     * @param maze лабиринт для отображения
     * @param useUnicode использовать Unicode символы
     */
    public static void outputMaze(Maze maze, boolean useUnicode) {
        outputMaze(maze, useUnicode, null);
    }

    /**
     * Отображает лабиринт с решением в консоли (статический метод).
     *
     * @param maze лабиринт для отображения
     * @param solution путь решения для отображения
     * @param useUnicode использовать Unicode символы
     */
    public static void outputMazeWithSolution(Maze maze, Path solution, boolean useUnicode) {
        outputMazeWithSolution(maze, solution, useUnicode, null);
    }
}

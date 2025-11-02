package academy.maze.utils;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;

import java.io.IOException;

/**
 * Фасад для вывода лабиринтов в разные места назначения.
 * Предоставляет унифицированный интерфейс для отображения лабиринтов в консоль или сохранения в файлы.
 */
public class MazeOutputService {
    private final MazeConsoleService consoleService;
    private final MazeFileService fileService;

    /**
     * Создает сервис вывода с указанными настройками.
     *
     * @param useUnicode использовать Unicode символы для отображения
     */
    public MazeOutputService(boolean useUnicode) {
        this.consoleService = new MazeConsoleService(useUnicode);
        this.fileService = new MazeFileService(useUnicode);
    }

    /**
     * Выводит лабиринт в консоль или сохраняет в файл.
     * Если указан файл - сохраняет лабиринт в файл, иначе выводит в консоль.
     *
     * @param maze лабиринт для вывода
     * @param outputFile путь к файлу для сохранения (null для вывода в консоль)
     * @throws IOException если произошла ошибка ввода-вывода при сохранении в файл
     */
    public void output(Maze maze, String outputFile) throws IOException {
        if (outputFile != null) {
            fileService.saveMaze(maze, outputFile);
        } else {
            consoleService.display(maze);
        }
    }

    /**
     * Выводит лабиринт с решением в консоль или сохраняет в файл.
     * Если указан файл - сохраняет лабиринт с решением в файл, иначе выводит в консоль.
     *
     * @param maze лабиринт для вывода
     * @param solution путь решения для отображения
     * @param outputFile путь к файлу для сохранения (null для вывода в консоль)
     * @throws IOException если произошла ошибка ввода-вывода при сохранении в файл
     */
    public void outputWithSolution(Maze maze, Path solution, String outputFile) throws IOException {
        if (outputFile != null) {
            fileService.saveSolution(maze, solution, outputFile);
        }
        else {
            consoleService.displayWithSolution(maze, solution);
        }
    }
}

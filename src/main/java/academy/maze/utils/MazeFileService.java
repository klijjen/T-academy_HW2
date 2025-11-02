package academy.maze.utils;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Сервис для сохранения лабиринтов в файлы.
 * Предоставляет методы для сохранения лабиринтов и их решений в файловую систему.
 */
public class MazeFileService {
    private final MazeVisualizer visualizer;

    /**
     * Создает сервис для работы с файлами с указанными настройками.
     *
     * @param useUnicode использовать Unicode символы для отображения
     */
    public MazeFileService(boolean useUnicode) {
        this.visualizer = new MazeVisualizer(useUnicode);
    }

    /**
     * Сохраняет лабиринт в файл.
     * Создает файл с текстовым представлением лабиринта.
     *
     * @param maze лабиринт для сохранения
     * @param filename имя файла для сохранения
     * @throws IOException если произошла ошибка ввода-вывода при создании файла или записи данных
     */
    public void saveMaze(Maze maze, String filename) throws IOException {
        saveToFile(visualizer.visualize(maze), filename);
    }

    /**
     * Сохраняет лабиринт с решением в файл.
     * Создает файл с текстовым представлением лабиринта и визуализацией пути решения.
     *
     * @param maze лабиринт для сохранения
     * @param solution путь решения для визуализации
     * @param filename имя файла для сохранения
     * @throws IOException если произошла ошибка ввода-вывода при создании файла или записи данных
     */
    public void saveSolution(Maze maze, Path solution, String filename) throws IOException {
        saveToFile(visualizer.visualize(maze, solution), filename);
    }

    /**
     * Сохраняет строковое содержимое в файл.
     *
     * @param content содержимое для сохранения
     * @param filename имя файла для сохранения
     * @throws IOException если произошла ошибка ввода-вывода при создании файла или записи данных
     */
    private void saveToFile(String content, String filename) throws IOException {
        Files.write(Paths.get(filename), content.getBytes());
    }
}

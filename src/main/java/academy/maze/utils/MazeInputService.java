package academy.maze.utils;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import static academy.maze.utils.Utils.validateDimensions;

/**
 * Сервис для загрузки лабиринтов из файлов.
 * Предоставляет упрощенный интерфейс для загрузки лабиринтов.
 */
public class MazeInputService {

    /**
     * Загружает лабиринт из файла.
     *
     * @param filename имя файла для загрузки
     * @return загруженный лабиринт
     * @throws IOException если файл не найден, недоступен для чтения или произошла ошибка ввода-вывода
     * @throws IllegalArgumentException если файл пуст, имеет недопустимые размеры или некорректный формат
     */
    public static Maze loadMaze(String filename) throws IOException {
        java.nio.file.Path filePath = java.nio.file.Path.of(filename);

        if (!Files.exists(filePath)) {
            throw new FileNotFoundException("File not found: " + filename);
        }

        if (!Files.isReadable(filePath)) {
            throw new IOException("No read permission for file: " + filename);
        }

        List<String> lines = Files.readAllLines(filePath);

        if (lines.isEmpty()) {
            throw new IllegalArgumentException("Maze file is empty: " + filename);
        }

        int height = lines.size();
        int width = lines.getFirst().length();

        validateDimensions(width, height);

        Maze maze = new Maze(width, height);

        for (int y = 0; y < height; y++) {
            String line = lines.get(y).trim();

            if (line.length() != width) {
                throw new IllegalArgumentException("Maze width mismatch in line " + (y + 1) + ". Expected: " + width + ", Actual: " + line.length());
            }

            for (int x = 0; x < width; x++) {
                char c = line.charAt(x);
                maze.setCell(x, y, CellType.getCellTypeByChar(c));
            }
        }

        return maze;
    }
}

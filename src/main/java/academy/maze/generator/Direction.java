package academy.maze.generator;

import academy.maze.dto.Point;

/**
 * Направления движения в лабиринте.
 * Используется для навигации и генерации лабиринтов.
 */
public enum Direction {
    /** Направление вверх */
    UP(0, -2),

    /** Направление вниз */
    DOWN(0, 2),

    /** Направление влево */
    LEFT(-2, 0),

    /** Направление вправо */
    RIGHT(2, 0);

    private final int dx;
    private final int dy;

    /**
     * Создает направление с указанными смещениями.
     *
     * @param dx смещение по оси X
     * @param dy смещение по оси Y
     */
    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Преобразует направление в точку со смещениями.
     *
     * @return точка с координатами (dx, dy)
     */
    public Point toPoint() {
        return new Point(dx, dy);
    }

}

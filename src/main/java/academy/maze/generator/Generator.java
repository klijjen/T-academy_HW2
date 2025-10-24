package academy.maze.generator;

import academy.maze.dto.Maze;
import academy.maze.solver.AStarSolver;
import academy.maze.solver.DijkstraSolver;
import academy.maze.solver.Solver;

public class Generator {
    private GeneratorStrategy strategy;

    public Generator(GeneratorStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy (GeneratorStrategy strategy) {
        this.strategy = strategy;
    }

    public Maze generate(int wight, int height) {
        return strategy.generate(wight, height);
    }

    public static Generator createDFSGenerator() {
        return new Generator(new DFSGenerator());
    }

    public static Generator createPrimGenerator() {
        return new Generator(new PrimGenerator());
    }
}

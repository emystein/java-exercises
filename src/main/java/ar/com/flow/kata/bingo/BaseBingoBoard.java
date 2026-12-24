package ar.com.flow.kata.bingo;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public abstract class BaseBingoBoard {
    protected final Cell[][] cells;

    public abstract BaseBingoBoard defineCell(int x, int y, String value);

    public abstract void markCell(int x, int y);

    public abstract boolean isInitialized();

    protected BaseBingoBoard(int width, int height) {
        this.cells = new Cell[width][height];
    }

    protected BaseBingoBoard(Cell[][] cells) {
        this.cells = cells;
    }

    public void addCell(Cell cellToAdd) {
        cells[cellToAdd.x()][cellToAdd.y()] = cellToAdd;
    }

    public Cell[][] getCells() {
        return cells;
    }

    public Cell getCellAt(int x, int y) {
        return cells[x][y];
    }

    public Set<String> getValues() {
        return allFilledCells()
                .stream()
                .map(Cell::value)
                .collect(Collectors.toSet());
    }

    public Cell cellForValue(String value) {
        return allFilledCells()
                .stream()
                .filter(cell -> cell.value().equals(value))
                .findFirst()
                .orElse(null);
    }

    public Set<Cell> allCells() {
        return Arrays
                .stream(cells)
                .flatMap(Arrays::stream)
                .collect(Collectors.toSet());
    }

    public Set<Cell> allFilledCells() {
        return allCells()
                .stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }

    public boolean allCellsAreFilled() {
        return !allFilledCells().isEmpty() && allFilledCells().equals(allCells());
    }
}

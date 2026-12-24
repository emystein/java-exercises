package ar.com.flow.kata.bingo;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public abstract class BaseBingoBoard {
    protected final Cell[][] cellGrid;

    public abstract BaseBingoBoard defineCell(int x, int y, String value);

    public abstract void markCellAt(int x, int y);

    public BaseBingoBoard(Cell[][] cellGrid) {
        this.cellGrid = cellGrid;
    }

    public void addCell(Cell cellToAdd) {
        cellGrid[cellToAdd.x()][cellToAdd.y()] = cellToAdd;
    }

    public Cell[][] getCellGrid() {
        return cellGrid;
    }

    public Cell getCellAt(int x, int y) {
        return cellGrid[x][y];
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
                .stream(cellGrid)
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

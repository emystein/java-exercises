package ar.com.flow.kata.bingo;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public abstract class BaseBingoBoard {
    protected final Cell[][] cellGrid;

    public abstract BaseBingoBoard defineCell(Coordinate coordinate, String value);

    public abstract void markCellAt(Coordinate coordinate);

    public BaseBingoBoard(Cell[][] cellGrid) {
        this.cellGrid = cellGrid;
    }

    public void addCell(Cell cellToAdd) {
        Coordinate coordinate = cellToAdd.coordinate();
        cellGrid[coordinate.x()][coordinate.y()] = cellToAdd;
    }

    public Cell[][] getCellGrid() {
        return cellGrid;
    }

    public Cell getCellAt(Coordinate coordinate) {
        return cellGrid[coordinate.x()][coordinate.y()];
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

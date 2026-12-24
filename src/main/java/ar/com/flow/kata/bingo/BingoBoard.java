package ar.com.flow.kata.bingo;

import java.util.Arrays;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * https://github.com/sammancoaching/Bingo-Refactoring-Kata
 */
public class BingoBoard {
	private final Cell[][] cellGrid;
	private boolean initialized;

	public BingoBoard(int width, int height) {
		cellGrid = new Cell[width][height];
		for (int x = 0; x < width; x++) {
			for (int y = 0; y < height; y++) {
				addCell(new EmptyCell(new Coordinate(x, y)));
			}
		}
	}

	public void defineCell(Coordinate coordinate, String value) {
		if (isInitialized()) {
			throw new IllegalStateException("cell already defined");
		}
		if (getCellAt(coordinate).hasContent()) {
			throw new IllegalStateException("Cell already defined");
		}
		var alreadyPresentCell = cellForValue(value);
		if (alreadyPresentCell.isPresent()) {
			throw new IllegalStateException("Value already present at Cell: " + alreadyPresentCell);
		}
		addCell(new UnmarkedCell(coordinate, value));
		initialized = allCells().allMatch(Cell::hasContent);
	}

	public void markCell(Coordinate coordinate) {
		if (!isInitialized()) {
			throw new IllegalStateException("Board not initialized");
		}
		addCell(getCellAt(coordinate).mark());
	}

	public boolean isMarked(Coordinate coordinate) {
		var cell = getCellAt(coordinate);
		return cell.hasContent() && cell.isMarked();
	}

	public boolean isInitialized() {
		return initialized;
	}

	public Cell getCellAt(Coordinate coordinate) {
		if (!containsCellAt(coordinate)) {
			throw new IllegalStateException("Cell not defined");
		}
		return cellGrid[coordinate.x()][coordinate.y()];
	}

    private boolean containsCellAt(Coordinate coordinate) {
        return allCells().anyMatch(cell -> cell.coordinate().equals(coordinate));
    }

    public Optional<Cell> cellForValue(String value) {
		return filledCells()
				.filter(cell -> cell.value().equals(value))
				.findFirst();
	}

	public Set<Cell> allFilledCells() {
		return filledCells().collect(Collectors.toSet());
	}

	private Stream<Cell> filledCells() {
		return allCells().filter(Cell::hasContent);
	}

	private Stream<Cell> allCells() {
		return Arrays.stream(cellGrid).flatMap(Arrays::stream);
	}

	private void addCell(Cell cell) {
		Coordinate coordinate = cell.coordinate();
		cellGrid[coordinate.x()][coordinate.y()] = cell;
	}
}

package ar.com.flow.kata.bingo;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * https://github.com/sammancoaching/Bingo-Refactoring-Kata
 */
public class BingoBoard {
	private static final Cell NO_MATCH = new EmptyCell(new Coordinate(-1, -1));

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
		if (getCellAt(coordinate).isPresent()) {
			throw new IllegalStateException("Cell already defined");
		}
		Cell alreadyPresentCell = cellForValue(value);
		if (alreadyPresentCell.isPresent()) {
			throw new IllegalStateException("Value already present at Cell: " + alreadyPresentCell);
		}
		addCell(new UnmarkedCell(coordinate, value));
		initialized = allCells().allMatch(Cell::isPresent);
	}

	public void markCell(Coordinate coordinate) {
		if (!isInitialized()) {
			throw new IllegalStateException("Board not initialized");
		}
		addCell(getCellAt(coordinate).mark());
	}

	public boolean isMarked(Coordinate coordinate) {
		Cell cell = getCellAt(coordinate);
		return cell.isPresent() && cell.isMarked();
	}

	public boolean isInitialized() {
		return initialized;
	}

	public Cell getCellAt(Coordinate coordinate) {
		return cellGrid[coordinate.x()][coordinate.y()];
	}

	public Cell cellForValue(String value) {
		return filledCells()
				.filter(cell -> cell.value().equals(value))
				.findFirst()
				.orElse(NO_MATCH);
	}

	public Set<Cell> allFilledCells() {
		return filledCells().collect(Collectors.toSet());
	}

	private Stream<Cell> filledCells() {
		return allCells().filter(Cell::isPresent);
	}

	private Stream<Cell> allCells() {
		return Arrays.stream(cellGrid).flatMap(Arrays::stream);
	}

	private void addCell(Cell cell) {
		Coordinate coordinate = cell.coordinate();
		cellGrid[coordinate.x()][coordinate.y()] = cell;
	}
}

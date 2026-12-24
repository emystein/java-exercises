package ar.com.flow.kata.bingoboard;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * https://github.com/sammancoaching/Bingo-Refactoring-Kata
 */
public class BingoBoard {
	private final Map<Coordinate, Cell> cells = new LinkedHashMap<>();
	private final Assertion<Cell> defineCellAssertions = new DefineCellAssertions(this);
	private final Assertion<BingoBoard> boardInitialized = new BoardInitializedAssertion();
	private final Assertion<Coordinate> coordinateOnBoard = new CoordinateOnBoardAssertion(this);
	private boolean initialized;

	public BingoBoard(int width, int height) {
		if (width < 0 || height < 0) {
			throw new NegativeArraySizeException(Integer.toString(width < 0 ? width : height));
		}
		for (int x = 0; x < width; x++) {
			for (int y = 0; y < height; y++) {
				addCell(new EmptyCell(new Coordinate(x, y)));
			}
		}
	}

	public void defineCell(Coordinate coordinate, String value) {
		var cell = new UnmarkedCell(coordinate, value);
		defineCellAssertions.check(cell);
		addCell(cell);
		initialized = allCellsStream().allMatch(Cell::hasContent);
	}

	public void markCell(Coordinate coordinate) {
		boardInitialized.check(this);
		addCell(cellAt(coordinate).mark());
	}

	public boolean isMarked(Coordinate coordinate) {
        return cellAt(coordinate).isMarked();
	}

	public boolean isInitialized() {
		return initialized;
	}

	public Cell cellAt(Coordinate coordinate) {
		coordinateOnBoard.check(coordinate);
		return cells.get(coordinate);
	}

	boolean containsCellAt(Coordinate coordinate) {
		return cells.containsKey(coordinate);
	}

	public Optional<Cell> cellForValue(String value) {
		return filledCellsStream()
				.filter(cell -> cell.value().equals(value))
				.findFirst();
	}

	public Set<Cell> allFilledCells() {
		return filledCellsStream().collect(Collectors.toSet());
	}

	private Stream<Cell> filledCellsStream() {
		return allCellsStream().filter(Cell::hasContent);
	}

	private Stream<Cell> allCellsStream() {
		return cells.values().stream();
	}

	private void addCell(Cell cell) {
		cells.put(cell.coordinate(), cell);
	}
}

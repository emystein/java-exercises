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
	private final Assertion<Cell> defineCellAssertions = new DefineCellAssertions(this);
	private final Assertion<BingoBoard> boardInitialized = new BoardInitializedAssertion();
	private final Assertion<Coordinate> coordinateOnBoard = new CoordinateOnBoardAssertion(this);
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
		var cell = new UnmarkedCell(coordinate, value);
		defineCellAssertions.check(cell);
		addCell(cell);
		initialized = allCellsStream().allMatch(Cell::hasContent);
	}

	public void markCell(Coordinate coordinate) {
		boardInitialized.check(this);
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
		coordinateOnBoard.check(coordinate);
		return cellGrid[coordinate.x()][coordinate.y()];
	}

	boolean containsCellAt(Coordinate coordinate) {
		return allCellsStream().anyMatch(cell -> cell.coordinate().equals(coordinate));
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
		return Arrays.stream(cellGrid).flatMap(Arrays::stream);
	}

	private void addCell(Cell cell) {
		Coordinate coordinate = cell.coordinate();
		cellGrid[coordinate.x()][coordinate.y()] = cell;
	}
}

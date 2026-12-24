package ar.com.flow.kata.bingo;

/**
 * https://github.com/sammancoaching/Bingo-Refactoring-Kata
 */
public class BingoBoard {
	private BaseBingoBoard board;

	public BingoBoard(int width, int height) {
		this.board = new UninitializedBingoBoard(width, height);
	}

	public void defineCell(Coordinate coordinate, String value) {
		board = board.defineCell(coordinate, value);
	}

	public void markCell(Coordinate coordinate) {
		board.markCellAt(coordinate);
	}

	public boolean isMarked(Coordinate coordinate) {
		Cell cell = board.getCellAt(coordinate);
		return cell.isPresent() && cell.isMarked();
	}

	public boolean isInitialized() {
		return board.allCellsAreFilled();
	}
}

package ar.com.flow.kata.bingo;

/**
 * https://github.com/sammancoaching/Bingo-Refactoring-Kata
 */
public class BingoBoard {
	private BaseBingoBoard board;

	public BingoBoard(int width, int height) {
		this.board = new UninitializedBingoBoard(width, height);
	}

	public void defineCell(int x, int y, String value) {
		board.defineCell(x, y, value);
		if (board.isInitialized()) {
            board = new InitializedBingoBoard(board.getCells());
		}
	}

	public void markCell(int x, int y) {
		board.markCell(x, y);
	}

	public boolean isMarked(int x, int y) {
		Cell cell = board.getCellAt(x, y);
		return cell != null && cell.isMarked();
	}

	public boolean isInitialized() {
		return board.isInitialized();
	}
}
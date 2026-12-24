package ar.com.flow.kata.bingo;

/**
 * https://github.com/sammancoaching/Bingo-Refactoring-Kata
 */
public class BingoBoard {
	private final Cell[][] cells;

	public BingoBoard(int width, int height) {
		this.cells = new Cell[width][height];
	}

	public void defineCell(int x, int y, String value) {
		if (cells[x][y] != null) {
			throw new IllegalStateException("cell already defined");
		}
		for (int c = 0; c < cells.length; c++) {
			for (int r = 0; r < cells[c].length; r++) {
				Cell cell = cells[c][r];
				if (cell != null && value.equals(cell.getValue()))
					throw new IllegalStateException(value + " already present at " + c + "," + r);
			}
		}
		cells[x][y] = new Cell(x, y, value);
	}

	public void markCell(int x, int y) {
		if (!isInitialized()) {
			throw new IllegalStateException("board not initialized");
		}
		cells[x][y] = new MarkedCell(x, y, cells[x][y].getValue());
	}

	public boolean isMarked(int x, int y) {
		return cells[x][y].isMarked();
	}

	public boolean isInitialized() {
		for (Cell[] row : cells) {
			for (Cell col : row) {
				if (col == null)
					return false;
			}
		}
		return true;
	}
}
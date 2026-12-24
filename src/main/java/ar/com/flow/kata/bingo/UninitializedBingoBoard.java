package ar.com.flow.kata.bingo;

public class UninitializedBingoBoard extends BaseBingoBoard {
    public UninitializedBingoBoard(int width, int height) {
        super(width, height);
    }

    @Override
    public BaseBingoBoard defineCell(int x, int y, String value) {
        if (cells[x][y] != null) {
            throw new IllegalStateException("cell already defined");
        }
        for (int c = 0; c < cells.length; c++) {
            for (int r = 0; r < cells[c].length; r++) {
                Cell cell = cells[c][r];
                if (cell != null && value.equals(cell.value()))
                    throw new IllegalStateException(value + " already present at " + c + "," + r);
            }
        }
        cells[x][y] = new UnmarkedCell(x, y, value);

        return isInitialized() ? new InitializedBingoBoard(cells) : this;
    }

    @Override
    public void markCell(int x, int y) {
        throw new IllegalStateException("board not initialized");
    }

    @Override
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

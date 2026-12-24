package ar.com.flow.kata.bingo;

public abstract class BaseBingoBoard {
    protected final Cell[][] cells;

    protected BaseBingoBoard(int width, int height) {
        this.cells = new Cell[width][height];
    }

    protected BaseBingoBoard(Cell[][] cells) {
        for (Cell[] row : cells) {
            for (Cell col : row) {
                if (col == null)
                    throw new IllegalStateException("board not initialized");
            }
        }
        this.cells = cells;
    }

    public abstract BaseBingoBoard defineCell(int x, int y, String value);

    public Cell[][] getCells() {
        return cells;
    }

    public Cell getCellAt(int x, int y) {
        return cells[x][y];
    }

    public abstract void markCell(int x, int y);

    public abstract boolean isInitialized();
}

package ar.com.flow.kata.bingo;

public class UninitializedBingoBoard extends BaseBingoBoard {
    public UninitializedBingoBoard(int width, int height) {
        super(new Cell[width][height]);
    }

    @Override
    public BaseBingoBoard defineCell(int x, int y, String value) {
        if (getCellAt(x, y) != null) {
            throw new IllegalStateException("Cell already defined");
        }
        var alreadyPresentCell = cellForValue(value);
        if (alreadyPresentCell != null) {
            throw new IllegalStateException("Value already present at Cell: " + alreadyPresentCell);
        }
        addCell(new UnmarkedCell(x, y, value));
        if (allCellsAreFilled()) {
            return new InitializedBingoBoard(getCellGrid());
        } else {
            return this;
        }
    }

    @Override
    public void markCellAt(int x, int y) {
        throw new IllegalStateException("Board not initialized");
    }
}

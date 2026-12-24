package ar.com.flow.kata.bingo;

public class UninitializedBingoBoard extends BaseBingoBoard {
    public UninitializedBingoBoard(int width, int height) {
        super(width, height);
    }

    @Override
    public BaseBingoBoard defineCell(int x, int y, String value) {
        if (getCellAt(x, y) != null) {
            throw new IllegalStateException("cell already defined");
        }
        var alreadyPresentCell = cellForValue(value);
        if (alreadyPresentCell != null) {
            throw new IllegalStateException(value + " already present at " + alreadyPresentCell.x() + "," + alreadyPresentCell.y());
        }
        addCell(new UnmarkedCell(x, y, value));
        return isInitialized() ? new InitializedBingoBoard(getCells()) : this;
    }

    @Override
    public void markCell(int x, int y) {
        throw new IllegalStateException("board not initialized");
    }

    @Override
    public boolean isInitialized() {
        return allCellsAreFilled();
    }
}

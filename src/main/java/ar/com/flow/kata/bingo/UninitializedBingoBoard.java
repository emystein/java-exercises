package ar.com.flow.kata.bingo;

public class UninitializedBingoBoard extends BaseBingoBoard {
    public UninitializedBingoBoard(int width, int height) {
        super(new Cell[width][height]);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                addCell(new EmptyCell(new Coordinate(x, y)));
            }
        }
    }

    @Override
    public BaseBingoBoard defineCell(Coordinate coordinate, String value) {
        if (getCellAt(coordinate).isPresent()) {
            throw new IllegalStateException("Cell already defined");
        }
        var alreadyPresentCell = cellForValue(value);
        if (alreadyPresentCell.isPresent()) {
            throw new IllegalStateException("Value already present at Cell: " + alreadyPresentCell);
        }
        addCell(new UnmarkedCell(coordinate, value));
        if (allCellsAreFilled()) {
            return new InitializedBingoBoard(getCellGrid());
        } else {
            return this;
        }
    }

    @Override
    public void markCellAt(Coordinate coordinate) {
        throw new IllegalStateException("Board not initialized");
    }
}

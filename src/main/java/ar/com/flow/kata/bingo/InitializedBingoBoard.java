package ar.com.flow.kata.bingo;

public class InitializedBingoBoard extends BaseBingoBoard {
    public InitializedBingoBoard(Cell[][] cells) {
        super(cells);
        if (!allCellsAreFilled()) {
            throw new IllegalStateException("board not initialized");
        }
    }

    @Override
    public BaseBingoBoard defineCell(Coordinate coordinate, String value) {
        throw new IllegalStateException("cell already defined");
    }

    @Override
    public void markCellAt(Coordinate coordinate) {
        addCell(getCellAt(coordinate).mark());
    }
}

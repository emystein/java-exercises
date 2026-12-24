package ar.com.flow.kata.bingo;

public class InitializedBingoBoard extends BaseBingoBoard {
    public InitializedBingoBoard(Cell[][] cells) {
        super(cells);
        if (!allCellsAreFilled()) {
            throw new IllegalStateException("board not initialized");
        }
    }

    @Override
    public BaseBingoBoard defineCell(int x, int y, String value) {
        throw new IllegalStateException("cell already defined");
    }

    @Override
    public void markCellAt(int x, int y) {
        cellGrid[x][y] = cellGrid[x][y].mark();
    }
}

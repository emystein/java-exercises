package ar.com.flow.kata.bingo;

public class InitializedBingoBoard extends BaseBingoBoard {
    public InitializedBingoBoard(Cell[][] cells) {
        super(cells);
    }

    @Override
    public BaseBingoBoard defineCell(int x, int y, String value) {
        throw new IllegalStateException("cell already defined");
    }

    @Override
    public void markCell(int x, int y) {
        cells[x][y] = cells[x][y].mark();
    }

    @Override
    public boolean isInitialized() {
        return true;
    }
}

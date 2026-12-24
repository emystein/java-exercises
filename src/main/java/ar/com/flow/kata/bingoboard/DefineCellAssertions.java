package ar.com.flow.kata.bingoboard;

final class DefineCellAssertions implements Assertion<Cell> {
    private final BingoBoard board;
    private final Assertion<BingoBoard> boardNotInitialized = new BoardNotInitializedAssertion();
    private final Assertion<Cell> cellEmpty = new CellEmptyAssertion();
    private final Assertion<String> uniqueValue;

    DefineCellAssertions(BingoBoard board) {
        this.board = board;
        uniqueValue = new UniqueValueAssertion(board);
    }

    @Override
    public void check(Cell cell) {
        boardNotInitialized.check(board);
        cellEmpty.check(board.cellAt(cell.coordinate()));
        uniqueValue.check(cell.value());
    }
}

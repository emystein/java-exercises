package ar.com.flow.kata.bingoboard;

final class CellEmptyAssertion implements Assertion<Cell> {
    @Override
    public void check(Cell cell) {
        if (cell.hasContent()) {
            throw new IllegalStateException("Cell already defined");
        }
    }
}

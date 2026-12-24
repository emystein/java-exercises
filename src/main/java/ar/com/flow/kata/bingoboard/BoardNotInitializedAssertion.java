package ar.com.flow.kata.bingoboard;

final class BoardNotInitializedAssertion implements Assertion<BingoBoard> {
    @Override
    public void check(BingoBoard board) {
        if (board.isInitialized()) {
            throw new IllegalStateException("Board already initialized");
        }
    }
}

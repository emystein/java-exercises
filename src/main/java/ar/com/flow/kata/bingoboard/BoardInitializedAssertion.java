package ar.com.flow.kata.bingoboard;

final class BoardInitializedAssertion implements Assertion<BingoBoard> {
    @Override
    public void check(BingoBoard board) {
        if (!board.isInitialized()) {
            throw new IllegalStateException("Board not initialized");
        }
    }
}

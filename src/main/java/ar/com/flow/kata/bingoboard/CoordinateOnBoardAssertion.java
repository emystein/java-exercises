package ar.com.flow.kata.bingoboard;

record CoordinateOnBoardAssertion(BingoBoard board) implements Assertion<Coordinate> {
    @Override
    public void check(Coordinate coordinate) {
        if (!board.containsCellAt(coordinate)) {
            throw new IllegalStateException("Cell not defined");
        }
    }
}

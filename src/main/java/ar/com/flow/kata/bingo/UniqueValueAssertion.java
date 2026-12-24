package ar.com.flow.kata.bingo;

record UniqueValueAssertion(BingoBoard board) implements Assertion<String> {
    @Override
    public void check(String value) {
        var existingCell = board.cellForValue(value);
        if (existingCell.isPresent()) {
            throw new IllegalStateException("Value already present at Cell: " + existingCell);
        }
    }
}

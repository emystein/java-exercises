package ar.com.flow.kata.bingoboard;

public final class UnmarkedCell extends Cell {
    public UnmarkedCell(Coordinate coordinate, String value) {
        super(coordinate, value);
    }

    @Override
    public boolean hasContent() {
        return true;
    }

    @Override
    public boolean isMarked() {
        return false;
    }

    @Override
    public MarkedCell mark() {
        return new MarkedCell(coordinate(), value());
    }
}

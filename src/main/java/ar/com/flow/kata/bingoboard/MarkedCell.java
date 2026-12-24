package ar.com.flow.kata.bingoboard;

public final class MarkedCell extends Cell {
    public MarkedCell(Coordinate coordinate, String value) {
        super(coordinate, value);
    }

    @Override
    public boolean hasContent() {
        return true;
    }

    @Override
    public boolean isMarked() {
        return true;
    }

    @Override
    public MarkedCell mark() {
        return this;
    }
}

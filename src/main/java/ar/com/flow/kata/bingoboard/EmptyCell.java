package ar.com.flow.kata.bingoboard;

public final class EmptyCell extends Cell {
    public EmptyCell(Coordinate coordinate) {
        super(coordinate, "");
    }

    @Override
    public boolean hasContent() {
        return false;
    }

    @Override
    public boolean isMarked() {
        return false;
    }

    @Override
    public MarkedCell mark() {
        throw new IllegalStateException("Cannot mark an empty cell");
    }
}

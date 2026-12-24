package ar.com.flow.kata.bingo;

public abstract sealed class Cell permits EmptyCell, UnmarkedCell, MarkedCell {
    private final Coordinate coordinate;
    private final String value;

    protected Cell(Coordinate coordinate, String value) {
        this.coordinate = coordinate;
        this.value = value;
    }

    public Coordinate coordinate() {
        return coordinate;
    }

    public String value() {
        return value;
    }

    public boolean isPresent() {
        return true;
    }

    public abstract boolean isMarked();

    public abstract MarkedCell mark();

    @Override
    public final boolean equals(Object other) {
        return other instanceof Cell cell && getClass() == cell.getClass()
                && coordinate.equals(cell.coordinate);
    }

    @Override
    public final int hashCode() {
        return coordinate.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[x=" + coordinate.x() + ", y=" + coordinate.y()
                + ", value=" + value + "]";
    }
}

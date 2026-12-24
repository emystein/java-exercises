package ar.com.flow.kata.bingo;

public abstract sealed class Cell permits UnmarkedCell, MarkedCell {
    private final int x;
    private final int y;
    private final String value;

    protected Cell(int x, int y, String value) {
        this.x = x;
        this.y = y;
        this.value = value;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public String value() {
        return value;
    }

    public abstract boolean isMarked();

    public abstract MarkedCell mark();

    @Override
    public final boolean equals(Object other) {
        return other instanceof Cell cell && getClass() == cell.getClass()
                && x == cell.x && y == cell.y;
    }

    @Override
    public final int hashCode() {
        return 31 * x + y;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[x=" + x + ", y=" + y + ", value=" + value + "]";
    }
}

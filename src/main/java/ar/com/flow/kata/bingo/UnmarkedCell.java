package ar.com.flow.kata.bingo;

public final class UnmarkedCell extends Cell {
    public UnmarkedCell(int x, int y, String value) {
        super(x, y, value);
    }

    @Override
    public boolean isMarked() {
        return false;
    }

    @Override
    public MarkedCell mark() {
        return new MarkedCell(x(), y(), value());
    }
}

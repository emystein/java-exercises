package ar.com.flow.kata.bingo;

public final class MarkedCell extends Cell {
    public MarkedCell(int x, int y, String value) {
        super(x, y, value);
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

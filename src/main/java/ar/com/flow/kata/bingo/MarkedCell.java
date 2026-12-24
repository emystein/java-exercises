package ar.com.flow.kata.bingo;

public class MarkedCell extends Cell {
    public MarkedCell(int x, int y, String value) {
        super(x, y, value);
    }

    public boolean isMarked() {
        return true;
    }
}

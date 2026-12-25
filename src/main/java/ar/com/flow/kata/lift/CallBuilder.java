package ar.com.flow.kata.lift;

public class CallBuilder {
    private int callingFloor;
    private Direction direction;

    public CallBuilder(int callingFloor) {
        this.callingFloor = callingFloor;
    }

    public CallBuilder fromFloor(int callingFloor) {
        this.callingFloor = callingFloor;
        return this;
    }

    public CallBuilder direction(Direction direction) {
        this.direction = direction;
        return this;
    }

    public Call build() {
        return new Call(callingFloor, direction);
    }
}

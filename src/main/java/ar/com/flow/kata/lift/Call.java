package ar.com.flow.kata.lift;

public class Call {
    private final int callingFloor;
    private final Direction direction;

    public Call(int callingFloor, Direction direction) {
        this.callingFloor = callingFloor;
        this.direction = direction;
    }

    public static CallBuilder fromFloor(int fromFloor) {
        return new CallBuilder(fromFloor);
    }

    public int getCallingFloor() {
        return callingFloor;
    }

    public Direction getDirection() {
        return direction;
    }
}

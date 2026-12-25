package ar.com.flow.kata.lift;

public record Signal(SignalKey key, int value) {
    public static Signal DOOR_OPEN_REQUESTED() {
        return new Signal(SignalKey.DOOR_OPEN_REQUESTED, 0);
    }

    public static Signal DOOR_CLOSE_REQUESTED() {
        return new Signal(SignalKey.DOOR_CLOSE_REQUESTED, 0);
    }

    public static Signal FLOOR_REQUESTED(int floor) {
        return new Signal(SignalKey.FLOOR_REQUESTED, floor);
    }

    public boolean hasKey(SignalKey key) {
        return key.equals(this.key);
    }

    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Signal signal1 = (Signal) o;
        return key == signal1.key;
    }

    public int hashCode() {
        return key.hashCode();
    }
}

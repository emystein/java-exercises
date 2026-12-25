package ar.com.flow.kata.lift;

public class FloorButton implements Button {
    private final int floor;

    public FloorButton(int floor) {
        this.floor = floor;
    }

    public Signal emitSignal() {
        return Signal.FLOOR_REQUESTED(floor);
    }
}

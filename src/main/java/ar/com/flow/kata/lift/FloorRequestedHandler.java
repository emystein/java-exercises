package ar.com.flow.kata.lift;

public class FloorRequestedHandler implements SignalHandler {
    private Signal signal;

    public void setSignal(Signal signal) {
        this.signal = signal;
    }

    public void actOn(Lift lift) {
        lift.closeDoor();
        lift.moveToFloor(signal.value());
        lift.openDoor();
    }
}

package ar.com.flow.kata.lift;

public class DoorOpenRequestedHandler implements SignalHandler {
    public void setSignal(Signal signal) {
        // empty
    }

    public void actOn(Lift lift) {
        lift.openDoor();
    }
}

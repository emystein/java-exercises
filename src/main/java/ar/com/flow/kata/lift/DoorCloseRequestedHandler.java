package ar.com.flow.kata.lift;

public class DoorCloseRequestedHandler implements SignalHandler {
    public void setSignal(Signal signal) {
        // empty
    }

    public void actOn(Lift lift) {
        lift.closeDoor();
    }
}

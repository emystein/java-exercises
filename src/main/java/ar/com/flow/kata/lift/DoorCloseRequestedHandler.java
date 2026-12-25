package ar.com.flow.kata.lift;

public class DoorCloseRequestedHandler implements SignalHandler {
    public void actOn(Lift lift) {
        lift.closeDoor();
    }
}

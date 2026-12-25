package ar.com.flow.kata.lift;

public class DoorOpenRequestedHandler implements SignalHandler {
    @Override
    public void actOn(Lift lift) {
        lift.openDoor();
    }
}

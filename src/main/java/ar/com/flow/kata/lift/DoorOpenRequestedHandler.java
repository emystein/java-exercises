package ar.com.flow.kata.lift;

import static ar.com.flow.kata.lift.SignalKey.DOOR_OPEN_REQUESTED;

public class DoorOpenRequestedHandler implements SignalHandler {
    public boolean canHandle(Signal signal) {
        return signal.hasKey(DOOR_OPEN_REQUESTED);
    }

    public void actOn(SignalOnLift signalOnLift) {
        signalOnLift.lift().openDoor();
    }
}

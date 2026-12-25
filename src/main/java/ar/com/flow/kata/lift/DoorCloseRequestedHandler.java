package ar.com.flow.kata.lift;

import static ar.com.flow.kata.lift.SignalKey.DOOR_CLOSE_REQUESTED;

public class DoorCloseRequestedHandler implements SignalHandler {
    public boolean canHandle(Signal signal) {
        return signal.hasKey(DOOR_CLOSE_REQUESTED);
    }

    public void actOn(SignalOnLift signalOnLift) {
        signalOnLift.lift().closeDoor();
    }
}

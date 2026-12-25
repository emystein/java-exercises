package ar.com.flow.kata.lift;

import static ar.com.flow.kata.lift.SignalKey.FLOOR_REQUESTED;

public class FloorRequestedHandler implements SignalHandler {
    public boolean canHandle(Signal signal) {
        return signal.hasKey(FLOOR_REQUESTED);
    }

    public void actOn(SignalOnLift signalOnLift) {
        var lift = signalOnLift.lift();
        var requestedFloor = signalOnLift.signal().value();
        lift.closeDoor();
        lift.moveToFloor(requestedFloor);
        lift.openDoor();
    }
}

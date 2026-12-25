package ar.com.flow.kata.lift;

public class FloorRequestedHandler implements SignalHandler {
    public void actOn(GignalOnLift signalOnLift) {
        var lift = signalOnLift.lift();
        var requestedFloor = signalOnLift.signal().value();
        lift.closeDoor();
        lift.moveToFloor(requestedFloor);
        lift.openDoor();
    }
}

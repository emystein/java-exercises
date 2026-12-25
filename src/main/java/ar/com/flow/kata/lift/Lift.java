package ar.com.flow.kata.lift;

import java.util.Map;

public class Lift implements ButtonListener {
    private final Dashboard dashboard;
    private final Map<SignalKey, SignalHandler> signalHandlers;
    private int floor = 1;
    private DoorState doorState = DoorState.OPEN;

    public Lift(Dashboard dashboard, Map<SignalKey, SignalHandler> signalHandlers) {
        this.dashboard = dashboard;
        this.dashboard.setListener(this);
        this.signalHandlers = signalHandlers;
    }

    public int getFloor() {
        return floor;
    }

    public void openDoor() {
        doorState = DoorState.OPEN;
    }

    public void closeDoor() {
        doorState = DoorState.CLOSED;
    }

    public void onSignal(Signal signal) {
        SignalHandler signalHandler = signalHandlers.get(signal.key());
        signalHandler.setSignal(signal);
        signalHandler.actOn(this);
    }

    public DoorState doorState() {
        return doorState;
    }

    public void moveToFloor(int requestedFloor) {
        if (doorState == DoorState.OPEN) {
            throw new IllegalStateException("Can't move with doors open");
        }
        floor = requestedFloor;
    }
}

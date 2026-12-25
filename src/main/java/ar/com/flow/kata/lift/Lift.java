package ar.com.flow.kata.lift;

import java.util.Map;

public class Lift implements ButtonListener {
    private final Dashboard dashboard;
    private final Map<Signal, SignalHandler> signalHandlers;
    private int floor;
    private boolean isOpen = true;

    public Lift(Dashboard dashboard, Map<Signal, SignalHandler> signalHandlers) {
        this.dashboard = dashboard;
        this.dashboard.setListener(this);
        this.signalHandlers = signalHandlers;
    }

    public int getFloor() {
        return floor;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public boolean isClosed() {
        return !isOpen;
    }

    public void openDoor() {
        isOpen = true;
    }

    public void closeDoor() {
        isOpen = false;
    }

    public void onSignal(Signal signal) {
        signalHandlers.get(signal).actOn(this);
    }
}

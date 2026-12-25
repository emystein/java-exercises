package ar.com.flow.kata.lift;

import java.util.List;

public class Lift implements SignalListener {
    private final Dashboard dashboard;
    private final List<SignalHandler> signalHandlers;
    private int floor = 1;
    private DoorState doorState = DoorState.OPEN;
    private Direction direction =  Direction.UP;

    public Lift(Dashboard dashboard, List<SignalHandler> signalHandlers) {
        this.dashboard = dashboard;
        this.dashboard.addListener(this);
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
        signalHandlers
                .stream()
                .filter(handler -> handler.canHandle(signal))
                .forEach(handler -> handler.actOn(new SignalOnLift(signal, this)));
    }

    public DoorState getDoorState() {
        return doorState;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public void moveToFloor(int requestedFloor) {
        if (doorState == DoorState.OPEN) {
            throw new IllegalStateException("Can't move with doors open");
        }
        floor = requestedFloor;
    }

    public void respondToCall(Call call) {
        this.closeDoor();
        this.setDirection(call.getDirection());
        this.moveToFloor(call.getCallingFloor());
        this.openDoor();
    }
}

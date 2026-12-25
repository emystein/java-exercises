package ar.com.flow.kata.lift;

public class OpenDoorButton implements Button {
    public Signal emitSignal() {
        return Signal.DOOR_OPEN_REQUESTED();
    }
}

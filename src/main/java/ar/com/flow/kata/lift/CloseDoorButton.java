package ar.com.flow.kata.lift;

public class CloseDoorButton implements Button {
    public Signal push() {
        return Signal.DOOR_CLOSE_REQUESTED();
    }
}

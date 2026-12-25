package ar.com.flow.kata.lift;

public class DoorOpenRequestedHandler implements SignalHandler {
    public void actOn(SignalOnLift signalOnLift) {
        signalOnLift.lift().openDoor();
    }
}

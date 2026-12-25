package ar.com.flow.kata.lift;

public class DoorOpenRequestedHandler implements SignalHandler {
    public void actOn(GignalOnLift signalOnLift) {
        signalOnLift.lift().openDoor();
    }
}

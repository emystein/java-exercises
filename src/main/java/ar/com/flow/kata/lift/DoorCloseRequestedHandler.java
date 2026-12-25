package ar.com.flow.kata.lift;

public class DoorCloseRequestedHandler implements SignalHandler {
    public void actOn(SignalOnLift signalOnLift) {
        signalOnLift.lift().closeDoor();
    }
}

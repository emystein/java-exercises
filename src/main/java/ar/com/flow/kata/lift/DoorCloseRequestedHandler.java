package ar.com.flow.kata.lift;

public class DoorCloseRequestedHandler implements SignalHandler {
    public void actOn(GignalOnLift signalOnLift) {
        signalOnLift.lift().closeDoor();
    }
}

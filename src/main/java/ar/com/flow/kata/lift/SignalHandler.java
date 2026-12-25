package ar.com.flow.kata.lift;

public interface SignalHandler {
    boolean canHandle(Signal signal);

    void actOn(SignalOnLift signalOnLift);
}

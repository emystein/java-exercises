package ar.com.flow.kata.lift;

public interface SignalHandler {
    void setSignal(Signal signal);
    void actOn(Lift lift);
}

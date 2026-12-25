package ar.com.flow.kata.lift;

import java.util.ArrayList;
import java.util.List;

public class Dashboard {
    private final List<Button> buttons;
    private final List<SignalListener> signalListeners = new ArrayList<>();

    public Dashboard(Button... buttons) {
        this.buttons = List.of(buttons);
    }

    public void addListener(SignalListener signalListener) {
        signalListeners.add(signalListener);
    }

    public void push(Button button) {
        for (SignalListener listener : signalListeners) {
            listener.onSignal(button.push());
        }
    }
}

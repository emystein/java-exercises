package ar.com.flow.kata.lift;

import java.util.List;

public class Dashboard {
    private final List<Button> buttons;
    private List<ButtonListener> listeners;

    public Dashboard(List<Button> buttons) {
        this.buttons = buttons;
    }

    public void setListener(ButtonListener... listener) {
        this.listeners = List.of(listener);
    }

    public void push(Button button) {
        for (ButtonListener listener : listeners) {
            listener.onSignal(button.emitSignal());
        }
    }
}

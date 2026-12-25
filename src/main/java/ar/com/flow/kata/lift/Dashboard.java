package ar.com.flow.kata.lift;

import java.util.List;

public class Dashboard {
    private final List<Button> buttons;
    private List<ButtonListener> buttonListeners;

    public Dashboard(List<Button> buttons) {
        this.buttons = buttons;
    }

    public void setListener(ButtonListener... buttonListeners) {
        this.buttonListeners = List.of(buttonListeners);
    }

    public void push(Button button) {
        for (ButtonListener listener : buttonListeners) {
            listener.onSignal(button.emitSignal());
        }
    }
}

package ar.com.flow.kata.lift;

import java.util.List;

public class Dashboard {
    private final List<Button> buttons;
    private ButtonListener listener;

    public Dashboard(List<Button> buttons) {
        this.buttons = buttons;
    }

    public void setListener(ButtonListener listener) {
        this.listener = listener;
    }

    public void push(Button button) {
        listener.onSignal(button.emitSignal());
    }
}

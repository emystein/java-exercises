package ar.com.flow.kata.lift;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class LiftTest {
    private Lift lift;
    private List<Button> buttons = new ArrayList<>();
    private Dashboard dashboard;
    private Button openDoorButton = new OpenDoorButton();
    private Button closeDoorButton = new CloseDoorButton();
    private Map<Signal, SignalHandler> signalHandlers = new HashMap<>();

    @BeforeEach
    public void setUp() {
        buttons.add(openDoorButton);
        buttons.add(closeDoorButton);
        signalHandlers.put(Signal.DOOR_OPEN_REQUESTED, new DoorOpenRequestedHandler());
        signalHandlers.put(Signal.DOOR_CLOSE_REQUESTED, new DoorCloseRequestedHandler());
        dashboard = new Dashboard(buttons);
        lift = new Lift(dashboard, signalHandlers);
    }

    @Test
    public void startsAtFirstFloorWithTheDoorOpen() {
        assertThat(lift.getFloor()).isEqualTo(0);
        assertThat(lift.isOpen()).isTrue();
    }

    @Test
    public void closeTheDoorWhenCloseButtonIsPushedInTheDashboard() {
        assertThat(lift.isClosed()).isFalse();
        dashboard.push(closeDoorButton);
        assertThat(lift.isClosed()).isTrue();
    }

    @Test
    public void openTheDoorWhenCloseButtonIsPushedInTheDashboard() {
        dashboard.push(closeDoorButton);
        dashboard.push(openDoorButton);
        assertThat(lift.isOpen()).isTrue();
        assertThat(lift.isClosed()).isFalse();
    }

//    @Test
//    public void whenRequestedFromAFloorThenItClosesTheDoorAndMoveToTheRequestedFloor() {
//        Lift lift = new Lift();
//        LiftCall call = LiftCall.fromFloor(1).direction(Direction.DOWN);
//        lift.respondToCall(call);
//        assertThat(lift.getFloor()).isEqualTo(1);
//        assertThat(lift.isOpen()).isTrue();
//    }
}

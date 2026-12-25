package ar.com.flow.kata.lift;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LiftTest {
    private Lift lift;
    private List<Button> buttons = new ArrayList<>();
    private Dashboard dashboard;
    private Button openDoorButton = new OpenDoorButton();
    private Button closeDoorButton = new CloseDoorButton();
    private Button firstFloorButton = new FloorButton(1);
    private Button secondFloorButton = new FloorButton(2);
    private Map<SignalKey, SignalHandler> signalHandlers = new HashMap<>();

    @BeforeEach
    public void setUp() {
        buttons.add(openDoorButton);
        buttons.add(closeDoorButton);
        buttons.add(firstFloorButton);
        buttons.add(secondFloorButton);
        signalHandlers.put(SignalKey.DOOR_OPEN_REQUESTED, new DoorOpenRequestedHandler());
        signalHandlers.put(SignalKey.DOOR_CLOSE_REQUESTED, new DoorCloseRequestedHandler());
        signalHandlers.put(SignalKey.FLOOR_REQUESTED, new FloorRequestedHandler());
        dashboard = new Dashboard(buttons);
        lift = new Lift(dashboard, signalHandlers);
    }

    @Test
    public void startsAtFirstFloorWithTheDoorOpen() {
        assertThat(lift.getFloor()).isEqualTo(1);
        assertThat(lift.getDoorState()).isEqualTo(DoorState.OPEN);
    }

    @Test
    public void closeTheDoorWhenCloseButtonIsPushedInTheDashboard() {
        dashboard.push(closeDoorButton);

        assertThat(lift.getDoorState()).isEqualTo(DoorState.CLOSED);
    }

    @Test
    public void openTheDoorWhenOpenButtonIsPushedInTheDashboard() {
        dashboard.push(closeDoorButton);

        dashboard.push(openDoorButton);

        assertThat(lift.getDoorState()).isEqualTo(DoorState.OPEN);
    }

    @Test
    public void moveToRequestedFloor() {
        assertThat(lift.getFloor()).isEqualTo(1);

        dashboard.push(secondFloorButton);

        assertThat(lift.getFloor()).isEqualTo(2);
        assertThat(lift.getDoorState()).isEqualTo(DoorState.OPEN);
    }

    @Test
    public void cantMoveToRequestedFloorWhileDoorsAreOpen() {
        lift.openDoor();

        assertThrows(IllegalStateException.class, () -> lift.moveToFloor(2));
    }

    @Test
    public void whenRequestedFromAFloorThenItClosesTheDoorAndMoveToTheRequestedFloor() {
        lift.closeDoor();
        lift.moveToFloor(2);
        lift.openDoor();

        Call call = Call.fromFloor(1).direction(Direction.UP).build();
        lift.respondToCall(call);

        assertThat(lift.getFloor()).isEqualTo(1);
        assertThat(lift.getDoorState()).isEqualTo(DoorState.OPEN);
        assertThat(lift.getDirection()).isEqualTo(Direction.UP);
    }
}

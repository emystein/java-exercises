package ar.com.flow.kata.lift;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LiftTest {
    private final Button openDoorButton = new OpenDoorButton();
    private final Button closeDoorButton = new CloseDoorButton();
    private final Button firstFloorButton = new FloorButton(1);
    private final Button secondFloorButton = new FloorButton(2);
    private final Dashboard dashboard = new Dashboard(openDoorButton, closeDoorButton, firstFloorButton, secondFloorButton);
    private final List<SignalHandler> signalHandlers = List.of(
            new DoorOpenRequestedHandler(),
            new DoorCloseRequestedHandler(),
            new FloorRequestedHandler()
    );
    private Lift lift;

    @BeforeEach
    public void setUp() {
        lift = new Lift(dashboard, signalHandlers);
    }

    @Test
    public void initialState() {
        assertThat(lift.getFloor()).isEqualTo(1);
        assertThat(lift.getDoorState()).isEqualTo(DoorState.OPEN);
        assertThat(lift.getDirection()).isEqualTo(Direction.UP);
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

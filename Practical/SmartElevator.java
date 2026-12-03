
import java.util.function.Consumer;

enum ElevatorState {
    IDLE,
    MOVING_UP,
    MOVING_DOWN,
    DOOR_OPEN
}

class Elevator {
    private ElevatorState state = ElevatorState.IDLE;

    void changeState(ElevatorState newState) {
        state = newState;
        System.out.println("Elevator state: " + state);
    }

    void operate(Consumer<Elevator> action) {
        action.accept(this);
    }
}

public class SmartElevator {
    public static void main(String[] args) {
        Elevator elevator = new Elevator();

        elevator.changeState(ElevatorState.IDLE);
        elevator.changeState(ElevatorState.MOVING_UP);
        elevator.changeState(ElevatorState.DOOR_OPEN);
        elevator.changeState(ElevatorState.IDLE);

        elevator.operate(e ->
            System.out.println("Elevator operation completed")
        );
    }
}

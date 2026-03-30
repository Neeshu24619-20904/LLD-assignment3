import java.util.*;

class ElevatorController {
    private List<Elevator> elevators;
    private ElevatorSelectionStrategy strategy;

    public ElevatorController(List<Elevator> elevators) {
        this.elevators = elevators;
        this.strategy = new NearestElevatorStrategy();
    }

    public void requestElevator(Request request) {
        Elevator elevator = strategy.selectElevator(elevators, request);
        assignElevator(elevator, request);
    }

    private void assignElevator(Elevator elevator, Request request) {
        elevator.setState(new MovingUpState());
        System.out.println("Elevator assigned");
    }
}
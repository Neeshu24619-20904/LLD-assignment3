import java.util.List;

class NearestElevatorStrategy implements ElevatorSelectionStrategy {
    public Elevator selectElevator(List<Elevator> elevators, Request request) {
        return elevators.get(0); // simplified
    }
}
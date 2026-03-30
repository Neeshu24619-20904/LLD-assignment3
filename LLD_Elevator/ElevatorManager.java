import java.util.List;

class ElevatorManager {
    private static ElevatorManager instance;
    private ElevatorController controller;

    private ElevatorManager() {
        controller = new ElevatorController(List.of(new Elevator(1), new Elevator(2)));
    }

    public static ElevatorManager getInstance() {
        if (instance == null) {
            instance = new ElevatorManager();
        }
        return instance;
    }

    public void requestElevator(Request request) {
        controller.requestElevator(request);
    }
}
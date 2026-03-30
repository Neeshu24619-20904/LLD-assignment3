class MovingDownState implements ElevatorState {
    public void handleRequest(Elevator e, Request r) {
        System.out.println("Moving Down...");
    }
}
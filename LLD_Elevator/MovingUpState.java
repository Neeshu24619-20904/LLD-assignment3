class MovingUpState implements ElevatorState {
    public void handleRequest(Elevator e, Request r) {
        System.out.println("Moving Up...");
    }
}
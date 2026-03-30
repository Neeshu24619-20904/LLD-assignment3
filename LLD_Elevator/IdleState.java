class IdleState implements ElevatorState {
    public void handleRequest(Elevator e, Request r) {
        if (r.destinationFloor > e.getCurrentFloor()) {
            e.setState(new MovingUpState());
        } else {
            e.setState(new MovingDownState());
        }
    }
}
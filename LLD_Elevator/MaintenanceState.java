class MaintenanceState implements ElevatorState {
    public void handleRequest(Elevator e, Request r) {
        System.out.println("Under Maintenance");
    }
}
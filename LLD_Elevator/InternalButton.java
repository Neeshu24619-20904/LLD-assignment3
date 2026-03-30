class InternalButton extends Button {
    private int destinationFloor;
    private ElevatorController controller;

    public InternalButton(int floor, ElevatorController controller) {
        this.destinationFloor = floor;
        this.controller = controller;
    }

    @Override
    public void press() {
        if (!isDisabled) {
            isPressed = true;
            controller.requestElevator(new Request(-1, destinationFloor));
        }
    }
}

class ExternalButton extends Button {
    private Direction direction;
    private ElevatorController controller;
    private int floor;

    public ExternalButton(int floor, Direction direction, ElevatorController controller) {
        this.floor = floor;
        this.direction = direction;
        this.controller = controller;
    }

    @Override
    public void press() {
        if (!isDisabled) {
            isPressed = true;
            controller.requestElevator(new Request(floor, -1));
        }
    }
}
class Floor {
    int floorNumber;
    ExternalButton upButton;
    ExternalButton downButton;
    boolean isUnderMaintenance;

    public Floor(int floor, ElevatorController controller) {
        this.floorNumber = floor;
        this.upButton = new ExternalButton(floor, Direction.UP, controller);
        this.downButton = new ExternalButton(floor, Direction.DOWN, controller);
    }

    public void disableButton() {
        upButton.isDisabled = true;
        downButton.isDisabled = true;
    }
}
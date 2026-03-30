class DisplayPanel implements Observer {
    @Override
    public void update(int floor, Direction direction) {
        System.out.println("Display: Floor " + floor + " Direction " + direction);
    }
}
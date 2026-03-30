import java.util.*;

class Elevator implements Subject {
    private int id;
    private int currentFloor;
    private ElevatorState state;
    private List<Observer> observers = new ArrayList<>();
    private int capacity = 1000;
    private int currentWeight = 0;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 0;
        this.state = new IdleState();
    }

    public void open() {
        System.out.println("Door opened");
    }

    public void close() {
        System.out.println("Door closed");
    }

    public boolean isOverweight() {
        return currentWeight > capacity;
    }

    public void setState(ElevatorState state) {
        this.state = state;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    @Override
    public void register(Observer o) {
        observers.add(o);
    }

    @Override
    public void remove(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(currentFloor, Direction.IDLE);
        }
    }
}
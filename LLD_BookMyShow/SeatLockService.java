import java.util.*;

class SeatLockService {
    private Set<String> lockedSeats = new HashSet<>();

    public synchronized boolean lockSeat(String seatId) {
        if (lockedSeats.contains(seatId)) return false;
        lockedSeats.add(seatId);
        return true;
    }

    public synchronized void unlockSeat(String seatId) {
        lockedSeats.remove(seatId);
    }
}
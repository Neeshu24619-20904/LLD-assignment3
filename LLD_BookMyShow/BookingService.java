import java.util.*;

class BookingService {
    private SeatLockService seatLockService;

    public BookingService(SeatLockService seatLockService) {
        this.seatLockService = seatLockService;
    }

    public Booking bookTicket(Show show, List<ShowSeat> selectedSeats, PaymentStrategy paymentStrategy) {

        // Lock seats
        for (ShowSeat seat : selectedSeats) {
            if (!seatLockService.lockSeat(seat.getSeat().getSeatId())) {
                throw new RuntimeException("Seat already locked");
            }
        }

        double total = 0;

        // Book seats
        for (ShowSeat seat : selectedSeats) {
            if (!seat.bookSeat()) {
                throw new RuntimeException("Seat already booked");
            }
            total += seat.getPrice();
        }

        // Payment
        paymentStrategy.pay(total);

        // Create booking
        Booking booking = new Booking(UUID.randomUUID().toString(), show, selectedSeats);
        booking.confirm();

        return booking;
    }
}
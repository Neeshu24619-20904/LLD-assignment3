import java.util.*;

class Booking {
    private String bookingId;
    private Show show;
    private List<ShowSeat> bookedSeats;
    private BookingStatus status;

    public Booking(String bookingId, Show show, List<ShowSeat> bookedSeats) {
        this.bookingId = bookingId;
        this.show = show;
        this.bookedSeats = bookedSeats;
        this.status = BookingStatus.CREATED;
    }

    public void confirm() {
        status = BookingStatus.CONFIRMED;
    }

    public void cancel() {
        status = BookingStatus.CANCELLED;
        for (ShowSeat seat : bookedSeats) {
            seat.cancelSeat();
        }
    }

    public BookingStatus getStatus() {
        return status;
    }
}
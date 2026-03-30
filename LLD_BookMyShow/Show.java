import java.util.*;

class Show {
    private String showId;
    private Movie movie;
    private List<ShowSeat> seats;
    private Screen screen;   // 👈 THIS WAS MISSING

    public Show(String showId, Movie movie, List<ShowSeat> seats, Screen screen) {
        this.showId = showId;
        this.movie = movie;
        this.seats = seats;
        this.screen = screen;
    }

    public List<ShowSeat> getSeats() { return seats; }
    public String getShowId() { return showId; }

    public Screen getScreen() {
        return screen;
    }
}
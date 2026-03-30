class ShowSeat {
    private Seat seat;
    private double price;
    private boolean booked;

    public ShowSeat(Seat seat, double price) {
        this.seat = seat;
        this.price = price;
        this.booked = false;
    }

    public synchronized boolean bookSeat() {
        if (booked) return false;
        booked = true;
        return true;
    }

    public synchronized void cancelSeat() {
        booked = false;
    }

    public Seat getSeat() { return seat; }
    public double getPrice() { return price; }
}
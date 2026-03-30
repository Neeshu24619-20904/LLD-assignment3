class DefaultPricingStrategy implements PricingStrategy {
    public double calculatePrice(ShowSeat seat) {
        return seat.getPrice();
    }
}
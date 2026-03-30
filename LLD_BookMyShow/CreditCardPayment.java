class CreditCardPayment implements PaymentStrategy {
    public boolean pay(double amount) {
        System.out.println("Paid via Credit Card: " + amount);
        return true;
    }
}
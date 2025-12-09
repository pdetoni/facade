public class PaymentService {

    public String processPayment(String guestName, double amount) {
        return "Payment of $" + amount + " processed for " + guestName + ".";
    }
}
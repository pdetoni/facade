public class HotelBookingFacade {

    private HotelService hotelService;
    private PaymentService paymentService;
    private NotificationService notificationService;

    public HotelBookingFacade() {
        this.hotelService = new HotelService();
        this.paymentService = new PaymentService();
        this.notificationService = new NotificationService();
    }

    public String bookHotel(String guestName, int nights, double amount) {

        String room = hotelService.reserveRoom(guestName, nights);
        String payment = paymentService.processPayment(guestName, amount);
        String confirmation = notificationService.sendConfirmation(guestName);

        return room + " " + payment + " " + confirmation;
    }
}

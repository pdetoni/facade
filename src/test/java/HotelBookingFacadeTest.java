import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HotelBookingFacadeTest {

    @Test
    void shouldCompleteHotelBooking() {
        HotelBookingFacade facade = new HotelBookingFacade();

        String result = facade.bookHotel("Alice", 3, 450.00);

        assertTrue(result.contains("Room reserved for Alice"));
        assertTrue(result.contains("Payment of $450.0 processed"));
        assertTrue(result.contains("Confirmation email sent"));
    }
}

package entities;

import lombok.Getter;
import lombok.Setter;

public class BookingDates {
    @Getter @Setter
    private String checkIn;
    @Getter @Setter
    private String checkout;

    public BookingDates() {}

    public BookingDates(String checkin, String checkout) {
        this.checkIn = checkin;
        this.checkout = checkout;
    }

}

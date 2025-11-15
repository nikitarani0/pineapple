package org;

public interface BookingService {

    void addBooking(Booking b);
    Booking removeBooking(int id);
    void listBookings();

    default void displayBookingSummary() {}
}

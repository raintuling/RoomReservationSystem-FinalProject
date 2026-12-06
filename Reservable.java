/**
 * Contract for anything that can be reserved and checked out.
 * Used through an interface-type reference in ReservationApp.
 */
public interface Reservable {
    // Returns true if the reservation succeeded, false if it was rejected
    boolean reserve(String guestName, int guests, int nights);

    // Frees the room so it becomes Vacant again
    void checkOut();
}

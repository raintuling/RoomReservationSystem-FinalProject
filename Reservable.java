public interface Reservable {
       boolean reserve(String guestName, int guests, int nights);

       void checkOut();
}

/** Abstract base class representing a generic inn room. */
public abstract class Room implements Reservable {
    private String roomNumber;
    private String roomType;
    private int capacity;
    private double ratePerNight;
    private boolean occupied;
    private String guestName;
    private int guests;
    private int nights;
    private String guestId;

    public Room(String roomNumber, String roomType, int capacity, double ratePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.occupied = false;
    }

    @Override
    public boolean reserve(String guestName, int guests, int nights) {
        if (occupied || guests < 1 || guests > capacity || nights < 1) {
            return false;
        }
        this.guestName = guestName;
        this.guests = guests;
        this.nights = nights;
        this.occupied = true;
        return true;
    }

    @Override
    public void checkOut() {
        this.occupied = false;
        this.guestName = null;
        this.guests = 0;
        this.nights = 0;
        this.guestId = null;
    }

    public boolean isVacant() {
        return !occupied;
    }

    public void setGuestId(String guestId) {
        this.guestId = guestId;
    }

    public String getGuestId() {
        return guestId;
    }

    public void extendNights(int extraNights) {
        if (extraNights > 0) {
            this.nights += extraNights;
        }
    }

    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public int getCapacity() { return capacity; }
    public double getRatePerNight() { return ratePerNight; }
    public String getGuestName() { return guestName; }
    public int getGuests() { return guests; }
    public int getNights() { return nights; }

    public String getStatus() {
        return occupied ? "OCCUPIED (" + guestName + ")" : "VACANT";
    }

    public abstract String getExtrasLabel();
    public abstract double computeExtras(int nights);

    public double computeCost(int nights) {
        return (ratePerNight * nights) + computeExtras(nights);
    }

    public void displayInfo() {
        System.out.println("Room " + roomNumber + " | " + roomType
                + " | Cap: " + capacity + " | PHP " + ratePerNight + "/night | " + getStatus());
    }
}
public abstract class Room implements Reservable {
    private final String roomNumber;
    private final String roomType;
    private final int capacity;
    private final double ratePerNight;
    private String status;
    private String guestName;
    private String guestId;
    private int nights;

    public Room(String roomNumber, String roomType, int capacity, double ratePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = "Vacant";
        this.nights = 0;
    }

    public String getRoomNumber()   {
        return roomNumber;
        }

    public String getRoomType()     {
        return roomType;
        }

    public int getCapacity()        {
        return capacity;
        }

    public double getRatePerNight() {
        return ratePerNight;
        }

    public String getStatus()       {
        return status;
        }

    public String getGuestName()    {
        return guestName;
        }

    public int getNights()          {
        return nights;
        }

    public String getGuestId()      {
        return guestId;
        }

    public void setGuestId(String guestId) {
        this.guestId = guestId;
        }

    public boolean isVacant()       {
        return status.equals("Vacant");
        }

    public abstract double computeExtras(int nights);
    public abstract String getExtrasLabel();
    public abstract double computeCost(int nights);

    @Override
    public boolean reserve(String guestName, int guests, int nights) {
        if (!isVacant() || guests < 1 || guests > capacity || nights < 1) {
            return false;
        }
        this.guestName = guestName;
        this.nights = nights;
        this.status = "Reserved";
        return true;
    }

    @Override
    public void checkOut() {
        this.guestName = "";
        this.guestId = "";
        this.nights = 0;
        this.status = "Vacant";
    }

    public void displayInfo() {
    String line = roomNumber + " | " + roomType + " | Capacity: " + capacity + " | PHP " + ratePerNight + " per night | " + status;
      System.out.println(line);
    }
}
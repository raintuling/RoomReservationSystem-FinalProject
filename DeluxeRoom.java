public class DeluxeRoom extends Room {
    private static final double BREAKFAST_PER_NIGHT = 250.00;

    public DeluxeRoom(String roomNumber, int capacity, double ratePerNight) {
        super(roomNumber, "Deluxe", capacity, ratePerNight);
    }

    @Override
    public double computeExtras(int nights) {
        return BREAKFAST_PER_NIGHT * nights;
    }

    @Override
    public String getExtrasLabel() {
        return "Breakfast";
    }

    @Override
    public double computeCost(int nights) {
        return getRatePerNight() * nights + computeExtras(nights);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("        (breakfast included: PHP " + BREAKFAST_PER_NIGHT + " per night)");   
    }
}

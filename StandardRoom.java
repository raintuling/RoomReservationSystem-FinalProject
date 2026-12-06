public class StandardRoom extends Room {

    public StandardRoom(String roomNumber, int capacity, double ratePerNight) {
        super(roomNumber, "Standard", capacity, ratePerNight);
    }

    @Override
    public double computeExtras(int nights) {
        return 0.0;
    }

    @Override
    public String getExtrasLabel() {
        return "Extra Fees: ";
    }

    @Override
    public double computeCost(int nights) {
        return getRatePerNight() * nights + computeExtras(nights);
    }
}

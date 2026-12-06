public class ReservationApp {
    private static Room[] rooms;
    public static void main(String[] args) {
        loadRooms();
        viewRooms();
    }

    private static void loadRooms() {
        rooms = new Room[] {
            new StandardRoom("101", 2, 1500.00),
            new StandardRoom("102", 2, 1500.00),
            new StandardRoom("103", 4, 2200.00),
            new DeluxeRoom("201", 2, 3000.00),
            new DeluxeRoom("202", 4, 4500.00),
            new DeluxeRoom("203", 3, 3800.00)
        };
    }

    private static void viewRooms() {
        System.out.println("\nROOM   TYPE      CAP  RATE              STATUS");
        System.out.println("---------------------------------------------------");
        for (Room r : rooms) {
            r.displayInfo();
        }
    }
}

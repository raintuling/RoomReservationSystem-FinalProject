import java.util.Scanner;

/** Main class: menu loop, reservation workflow, validation and summary. */
public class ReservationApp {
    private static Room[] rooms;
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadRooms();
        int choice;
        do {
            System.out.println("\n===== INN ROOM RESERVATION SYSTEM =====");
            System.out.println("[1] View rooms  [2] Reserve  [3] Check out  [0] Exit");
            choice = readInt("Choose: ");
            switch (choice) {
                case 1: viewRooms();    break;
                case 2: reserveRoom();  break;
                case 3: checkOutRoom(); break;
                case 0: System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Invalid choice. Enter 0, 1, 2 or 3.");
            }
        } while (choice != 0);
    }
   
    // ---------- Student A: sample data and display ----------
    private static void loadRooms() {
        rooms = new Room[] {
            new StandardRoom("101", 2, 1500.00),
            new StandardRoom("102", 2, 1500.00),
            new StandardRoom("103", 4, 2200.00),
                  };
        rooms[1].reserve("Maria Santos", 2, 2);   // one room already taken at startup
    }

    private static void viewRooms() {
        System.out.println("\n--- ROOMS ---");
        for (Room r : rooms) {      // polymorphism: overridden displayInfo()
            r.displayInfo();
        }
    }

    // ---------- Student B: workflow, validation, summary ----------
    private static Room findRoom(String number) {
        for (Room r : rooms) {
            if (r.getRoomNumber().equals(number)) {
                return r;
            }
        }
        return null;
    }

    private static void reserveRoom() {
        viewRooms();
        Room room = null;
        while (room == null) {
            System.out.print("\nEnter room number (0 to cancel): ");
            String number = sc.nextLine().trim();
            if (number.equals("0")) {
                return;
            }
            room = findRoom(number);
            if (room == null) {
                System.out.println("Room " + number + " does not exist.");
            } else if (!room.isVacant()) {
                System.out.println("Room " + number + " is already reserved.");
                room = null;
            }
        }

        String guest = "";
        while (guest.isEmpty()) {
            System.out.print("Guest name: ");
            guest = sc.nextLine().trim();
            if (guest.isEmpty()) {
                System.out.println("Guest name cannot be empty.");
            }
        }

        int guests = readInt("Number of guests: ");
        while (guests < 1 || guests > room.getCapacity()) {
            System.out.println("Room " + room.getRoomNumber() + " fits 1 to "
                    + room.getCapacity() + " guest/s only.");
            guests = readInt("Number of guests: ");
        }

        int nights = readInt("Number of nights: ");
        while (nights < 1) {
            System.out.println("Nights must be at least 1.");
            nights = readInt("Number of nights: ");
        }

        Reservable reservable = room;    // interface-type reference
        if (reservable.reserve(guest, guests, nights)) {
            printSummary(room, guest, guests, nights);
        } else {
            System.out.println("Reservation failed.");
        }
    }

    private static void printSummary(Room room, String guest, int guests, int nights) {
        double base = room.getRatePerNight() * nights;
        System.out.println("\n----- RESERVATION SUMMARY -----");
        System.out.println("Guest: " + guest + " (" + guests + " guest/s)");
        System.out.printf("%s Room %s x %d night/s   PHP %,10.2f%n",
                room.getRoomType(), room.getRoomNumber(), nights, base);
        System.out.printf("%-26s PHP %,10.2f%n",
                room.getExtrasLabel(), room.computeExtras(nights));
        System.out.printf("%-26s PHP %,10.2f%n", "TOTAL", room.computeCost(nights));
        System.out.println("Room " + room.getRoomNumber() + " is now " + room.getStatus() + ".");
    }

    private static void checkOutRoom() {
        System.out.print("Enter room number to check out: ");
        Room room = findRoom(sc.nextLine().trim());
        if (room == null) {
            System.out.println("Room does not exist.");
        } else if (room.isVacant()) {
            System.out.println("Room " + room.getRoomNumber() + " is already vacant.");
        } else {
            Reservable reservable = room;
            reservable.checkOut();
            System.out.println("Room " + room.getRoomNumber() + " is now " + room.getStatus() + ".");
        }
    }

    // Reads an integer safely; wrong input shows a message instead of crashing
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}

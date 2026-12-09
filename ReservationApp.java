import java.util.Scanner;

public class ReservationApp {
    private static Room[] rooms;
    private static final Scanner sc = new Scanner(System.in);

    private static final String[] ID_NAMES   = {"Passport", "National ID", "PWD ID", "Senior Citizen ID"};
    private static final int[]    ID_LENGTHS = {9, 16, 16, 10};
    private static final double   DISCOUNT_RATE = 0.20;

    public static void main(String[] args) {
        loadRooms();
        int choice;
        do {
            System.out.println("\n===== ASHRAIN HOTEL =====");
            System.out.println("[1] View rooms\n[2] Reserve\n[3] Check out\n[4] Rules and Regulations\n[0] Exit");
            choice = readInt("Choose: ");
            switch (choice) {
                case 1: viewRooms();    break;
                case 2: reserveRoom();  break;
                case 3: checkOutRoom(); break;
                case 4: showRules();    break;
                case 0: System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Invalid choice. Enter 0, 1, 2, 3 or 4.");
            }
        } while (choice != 0);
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
        rooms[1].reserve("Maria Santos", 2, 2);
        rooms[1].setGuestId("1234567890123456");
    }

    private static void viewRooms() {
        System.out.println("\n--- ROOMS ---");
        for (Room r : rooms) {
            r.displayInfo();
        }
    }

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
        Room room = chooseVacantRoom();
        if (room == null) {
            return;
        }

        String guest = readGuestName();
        int idType = readIdType();
        String idNumber = readIdNumber(idType);
        System.out.println("ID verified: " + ID_NAMES[idType] + ".");

        int guests = readInt("Number of guests: ", 1, room.getCapacity(),
                "Room " + room.getRoomNumber() + " fits 1 to " + room.getCapacity() + " guest/s only.");
        int nights = readInt("Number of nights: ", 1, Integer.MAX_VALUE, "Nights must be at least 1.");

        printBill("RESERVATION DETAILS (PENDING CONFIRMATION)", room, guest, guests, nights, idType, idNumber);
        System.out.println("Reminder: reservations are non-refundable once confirmed.");
        if (!askYesNo("Confirm reservation? (Y/N): ")) {
            System.out.println("Reservation cancelled. Room " + room.getRoomNumber() + " stays vacant.");
            return;
        }

        Reservable reservable = room;
        if (reservable.reserve(guest, guests, nights)) {
            room.setGuestId(idNumber);
            printBill("OFFICIAL RECEIPT", room, guest, guests, nights, idType, idNumber);
            System.out.println("YOUR ROOM NUMBER: " + room.getRoomNumber());
            System.out.println("Room " + room.getRoomNumber() + " is now " + room.getStatus() + ".");
            System.out.println("Note: This reservation is non-refundable.");
        } else {
            System.out.println("Reservation failed.");
        }
    }

    private static Room chooseVacantRoom() {
        while (true) {
            System.out.print("\nEnter room number (0 to cancel): ");
            String number = sc.nextLine().trim();
            if (number.equals("0")) {
                return null;
            }
            Room room = findRoom(number);
            if (room == null) {
                System.out.println("Room " + number + " does not exist.");
            } else if (!room.isVacant()) {
                System.out.println("Room " + number + " is already reserved.");
            } else {
                return room;
            }
        }
    }

    private static String readGuestName() {
        while (true) {
            System.out.print("Guest name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Guest name cannot be empty.");
            } else if (name.matches(".*[0-9].*")) {
                System.out.println("Guest name cannot contain numbers or digits.");
            } else {
                return name;
            }
        }
    }

    private static void printBill(String title, Room room, String guest, int guests, int nights,
                                  int idType, String idNumber) {
        double total = room.computeCost(nights);

        System.out.println("\n----- " + title + " -----");
        System.out.println("Guest Name  : " + guest + " (" + guests + " guest/s)");
        System.out.println("ID          : " + ID_NAMES[idType] + " (****" + idNumber.substring(idNumber.length() - 4) + ")");
        System.out.printf("%s Room %s x %d night/s   PHP %,10.2f%n",
                room.getRoomType(), room.getRoomNumber(), nights, room.getRatePerNight() * nights);
        System.out.printf("%-26s PHP %,10.2f%n", room.getExtrasLabel(), room.computeExtras(nights));

        if (idType == 2 || idType == 3) {
            double discount = total * DISCOUNT_RATE;
            total = total - discount;
            System.out.printf("%-26s PHP %,10.2f%n",
                    "Discount (" + (int) (DISCOUNT_RATE * 100) + "%)", -discount);
        }
        System.out.printf("%-26s PHP %,10.2f%n", "TOTAL", total);
    }

    private static void checkOutRoom() {
        System.out.print("Enter room number to check out: ");
        Room room = findRoom(sc.nextLine().trim());
        if (room == null) {
            System.out.println("Room does not exist.");
        } else if (room.isVacant()) {
            System.out.println("Room " + room.getRoomNumber() + " is already vacant.");
        } else if (!verifyGuestId(room)) {
            System.out.println("Check-out cancelled. Room " + room.getRoomNumber() + " is still reserved.");
        } else {
            String guest = room.getGuestName();
            Reservable reservable = room;
            reservable.checkOut();
            System.out.println("Thank you, " + guest + ". Room " + room.getRoomNumber()
                    + " is now " + room.getStatus() + ".");
        }
    }

    private static boolean verifyGuestId(Room room) {
        for (int attempts = 3; attempts > 0; attempts--) {
            System.out.print("Enter the ID number used when reserving: ");
            if (cleanId(sc.nextLine()).equals(room.getGuestId())) {
                return true;
            }
            System.out.println("ID does not match." + (attempts > 1 ? " Attempts left: " + (attempts - 1) : ""));
        }
        return false;
    }

    private static void showRules() {
        System.out.println("\n===== RULES AND REGULATIONS =====");
        System.out.println("1. All reservations are NON-REFUNDABLE once confirmed.");
        System.out.println("2. All guests must present a valid government-issued photo ID upon arrival. ");
        System.out.println("   (Passport, National ID, PWD ID or Senior Citizen ID).");
        System.out.println("3. Noise levels must be kept low during designated quiet hours, usually between 10:00 PM and 7:00 AM. Loud music, hallway disturbances,");
        System.out.println("   and parties are strictly prohibited to avoid disrupting other guests.");
        System.out.println("4. Guests are financially responsible for any intentional or accidental damage to room furnishings, fixtures, or hotel property,");
        System.out.println("   as well as missing items such as towels, bathrobes, or electronics. Repair or replacement costs are charged directly to the guest's");
        System.out.println("   payment method on file.");
        System.out.println("5. Guests must follow posted rules and operating hours for facilities such as swimming pools, fitness centers, and spa");
        System.out.println("6. A reserved room must be checked out before it can be reserved again.");
    }

    private static int readIdType() {
        System.out.println("\nSelect a valid government ID:");
        for (int i = 0; i < ID_NAMES.length; i++) {
            System.out.println("[" + (i + 1) + "] " + ID_NAMES[i]);
        }
        return readInt("ID type: ", 1, ID_NAMES.length, "Please choose 1 to " + ID_NAMES.length + ".") - 1;
    }

    private static String readIdNumber(int idType) {
        int length = ID_LENGTHS[idType];
        boolean digitsOnly = (idType != 0);
        String allowed = digitsOnly ? "[0-9]+" : "[A-Z0-9]+";
        String kind = digitsOnly ? "digits" : "letters/digits";
        while (true) {
            System.out.print(ID_NAMES[idType] + " number (" + length + " " + kind + "): ");
            String id = cleanId(sc.nextLine());
            if (id.length() == length && id.matches(allowed)) {
                return id;
            }
            System.out.println("Invalid. " + ID_NAMES[idType] + " number must be exactly "
                    + length + " " + kind + ".");
        }
    }

    private static String cleanId(String text) {
        return text.trim().replace("-", "").replace(" ", "").toUpperCase();
    }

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

    private static int readInt(String prompt, int min, int max, String errorMessage) {
        int value = readInt(prompt);
        while (value < min || value > max) {
            System.out.println(errorMessage);
            value = readInt(prompt);
        }
        return value;
    }

    private static boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = sc.nextLine().trim().toUpperCase();
            if (answer.equals("Y")) {
                return true;
            }
            if (answer.equals("N")) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }
}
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
<<<<<<< HEAD
            new DeluxeRoom("201", 2, 3000.00),
            new DeluxeRoom("202", 4, 4500.00),
            new DeluxeRoom("203", 3, 3800.00)
        };
        rooms[1].reserve("Maria Santos", 2, 2);   // one room already taken at startup
        rooms[1].setGuestId("ID-102");
=======
                  };
        rooms[1].reserve("Maria Santos", 2, 2);  
>>>>>>> abd865e0e48533a4327c81df79ad6c62793035eb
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

        String guestId = "";
        while (guestId.isEmpty()) {
            System.out.print("Guest ID number: ");
            guestId = sc.nextLine().trim();
            if (guestId.isEmpty()) {
                System.out.println("Guest ID cannot be empty.");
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

<<<<<<< HEAD
        // Pre-confirmation summary (not yet reserved)
        System.out.println("\n----- RESERVATION DETAILS (PENDING CONFIRMATION) -----");
        System.out.println("Guest Name  : " + guest);
        System.out.println("Guest ID    : " + guestId);
        System.out.println("Room        : " + room.getRoomType() + " Room " + room.getRoomNumber());
        System.out.println("Guests      : " + guests);
        System.out.println("Nights      : " + nights);
        System.out.println("Total Cost  : PHP " + room.computeCost(nights));
        System.out.println("------------------------------------------------------");

        String confirmChoice = "";
        while (!confirmChoice.equalsIgnoreCase("CONFIRM") && !confirmChoice.equalsIgnoreCase("NO")) {
            System.out.print("Type CONFIRM to proceed or NO to cancel: ");
            confirmChoice = sc.nextLine().trim();
            if (!confirmChoice.equalsIgnoreCase("CONFIRM") && !confirmChoice.equalsIgnoreCase("NO")) {
                System.out.println("Invalid input. Please type CONFIRM or NO.");
            }
        }

        if (confirmChoice.equalsIgnoreCase("NO")) {
            System.out.println("Reservation cancelled. Room " + room.getRoomNumber() + " remains VACANT.");
            return;
        }

        // Confirmed -> save reservation and print official receipt
        Reservable reservable = room;    // interface-type reference
=======
        Reservable reservable = room;    
>>>>>>> abd865e0e48533a4327c81df79ad6c62793035eb
        if (reservable.reserve(guest, guests, nights)) {
            room.setGuestId(guestId);
            printReceipt(room, guest, guestId, guests, nights);
        } else {
            System.out.println("Reservation failed.");
        }
    }

    private static void printReceipt(Room room, String guest, String guestId, int guests, int nights) {
        double base = room.getRatePerNight() * nights;
        System.out.println("\n========== OFFICIAL RESERVATION RECEIPT ==========");
        System.out.println("Guest   : " + guest + " (" + guests + " guest/s)");
        System.out.println("Guest ID: " + guestId);
        System.out.println(room.getRoomType() + " Room " + room.getRoomNumber()
                + " x " + nights + " night/s : PHP " + base);
        System.out.println(room.getExtrasLabel() + " : PHP " + room.computeExtras(nights));
        System.out.println("TOTAL : PHP " + room.computeCost(nights));
        System.out.println("Status: Room " + room.getRoomNumber() + " is now " + room.getStatus() + ".");
        System.out.println("====================================================");
    }

    private static void checkOutRoom() {
        System.out.print("Enter room number to check out (0 to cancel): ");
        String number = sc.nextLine().trim();
        if (number.equals("0")) {
            return;
        }

        Room room = findRoom(number);
        if (room == null) {
            System.out.println("Room does not exist.");
            return;
        }
        if (room.isVacant()) {
            System.out.println("Room " + room.getRoomNumber() + " is already vacant.");
            return;
        }

        // Prevent checking out a room the user did not reserve
        System.out.print("Enter your ID for verification: ");
        String inputId = sc.nextLine().trim();
        if (room.getGuestId() == null || !room.getGuestId().equalsIgnoreCase(inputId)) {
            System.out.println("Verification failed. You cannot check out a room you did not reserve.");
            return;
        }

        // Ask if guest wants to extend stay in the same room
        System.out.print("Do you want to extend your stay in Room " + room.getRoomNumber() + "? (Y/N): ");
        String extendChoice = sc.nextLine().trim();

        if (extendChoice.equalsIgnoreCase("Y") || extendChoice.equalsIgnoreCase("YES")) {
            int extraNights = readInt("How many nights would you like to extend? ");
            while (extraNights < 1) {
                System.out.println("Extension must be at least 1 night.");
                extraNights = readInt("How many nights would you like to extend? ");
            }
            room.extendNights(extraNights);
            System.out.println("\nStay extended! Updated reservation receipt:");
            printReceipt(room, room.getGuestName(), room.getGuestId(), room.getGuests(), room.getNights());
        } else {
            Reservable reservable = room;
            reservable.checkOut();
            System.out.println("Check-out complete. Room " + room.getRoomNumber() + " is now " + room.getStatus() + ".");
        }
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
}
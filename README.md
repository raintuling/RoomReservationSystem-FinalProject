AshRain Hotel: Room Reservation System

IT-OOPROG21 Final Semester Project (Java console application)

## Members and Section
Rainier Louise M. Tuling 
Nash Igot
Section: BSIT-2E 

## About the Project

A menu-driven Java console program for a small hotel. When the program starts, sample rooms are loaded into an array. 
The user can view the rooms, reserve one, check out, and read the hotel's rules. A reservation runs from listing to summary,
 and the room status changes from Vacant to Reserved and back to Vacant on check-out.

Features:

Main menu:
[1] View rooms
[2] Reserve
[3] Check out
[4] Rules and Regulations
[0] Exit
```

The menu repeats until the user chooses Exit.

- **View rooms:** shows room number, type, capacity, rate per night and status (Vacant / Reserved). Deluxe rooms also show that breakfast is included.
- **Reserve a room:**
  1. Choose a vacant room (enter `0` to cancel).
  2. Enter the guest name. Names cannot be empty or contain digits.
  3. Choose a government ID (Passport, National ID, PWD ID or Senior Citizen ID) and enter the ID number. Each ID has a fixed length, and dashes and spaces are ignored.
  4. Enter the number of guests (must not exceed the room capacity) and the number of nights (at least 1).
  5. Review the **Reservation Details (Pending Confirmation)** screen and confirm with `Y` or `N`.
  6. On `Y`, the room is marked Reserved and an **Official Receipt** prints with the room number. On `N`, the reservation is cancelled.
- **Cost:** rate × nights, plus extras by room type (Deluxe: breakfast PHP 250.00 per night). Guests who use a **PWD ID** or **Senior Citizen ID** get a **20% discount** on the total.
- **Check out:** the guest must enter the same ID number used when reserving (3 tries). After a correct ID, the room becomes Vacant again.
- **Rules and Regulations:** shows the hotel rules, including that all reservations are **non-refundable** once confirmed.
- **Input checks:** wrong menu numbers, non-numeric input, unknown or already reserved rooms, too many guests, invalid nights, wrong ID length and empty or numeric names show a message instead of crashing.

**Accepted IDs**
Passport = 9 letters/digits 
National ID = 16 digits 
PWD ID = 16 digits 
Senior Citizen ID = 10 digits 

**Sample rooms loaded at startup**

| Room | Type | Capacity | Rate per night | Status at start |
| --- | --- | --- | --- | --- |
| 101 | Standard | 2 | PHP 1,500.00 | Vacant |
| 102 | Standard | 2 | PHP 1,500.00 | Reserved (Maria Santos) |
| 103 | Standard | 4 | PHP 2,200.00 | Vacant |
| 201 | Deluxe | 2 | PHP 3,000.00 | Vacant |
| 202 | Deluxe | 4 | PHP 4,500.00 | Vacant |
| 203 | Deluxe | 3 | PHP 3,800.00 | Vacant |

To test check-out on room 102, use the ID number `1234567890123456`.

## How to Run

Requires the Java Development Kit (JDK). In the project folder:

```
javac *.java
java ReservationApp
```

## Contributions

Rainier Louise M. Tuling
- Created the repository and the room display format
- `StandardRoom` and `DeluxeRoom` (breakfast extra)
- Sample room data (`loadRooms`) and `viewRooms`
- Check-in restrictions: guest name without digits
- Government ID requirements and ID number length limits
- PWD / Senior Citizen 20% discount
- Rules and Regulations menu

Nash Igot
- `Reservable` interface
- `ReservationApp` main class: menu loop and reservation workflow (room choice, guests, nights, cost computation, summary)
- Reservation confirmation (pending confirmation)
- ID verification at check-out


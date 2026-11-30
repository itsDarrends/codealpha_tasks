# Hotel Reservation System

A console-based hotel reservation application in Java built with object-oriented design and local file persistence.

## Features

- **Search Available Rooms:** View unbooked rooms along with category (`Standard`, `Deluxe`, `Suite`) and nightly rate.
- **Book a Room:** Select an available room, enter guest details and number of nights, calculate total cost, simulate payment confirmation, and reserve the room.
- **View Reservations:** List all active reservations with guest name, room number, stay duration, and total amount.
- **Cancel Reservation:** Cancel an existing booking by room number and release the room back to available status.
- **File Persistence:** Automatically saves and reloads reservations using `reservations.txt`.

## Project Structure

```text
hotel-reservation/
├── Room.java
├── Reservation.java
├── ReservationStorage.java
├── HotelReservationSystem.java
├── Main.java
└── README.md
```

- `Room.java` — Models a hotel room (`number`, `category`, `pricePerNight`, and booking state).
- `Reservation.java` — Models a booking record and formats reservation summary output.
- `ReservationStorage.java` — Handles reading and writing reservation records to `reservations.txt`.
- `HotelReservationSystem.java` — Manages room inventory, booking rules, and cancellation logic.
- `Main.java` — Runs the interactive CLI menu and handles console input/output.

## Prerequisites

- Java Development Kit (JDK) 17 or higher (uses Java `switch` expressions and `String.isBlank()`).

## Build and Run

Compile all source files from the project directory:

```bash
javac *.java
```

Start the application:

```bash
java Main
```

## Data Storage

Active bookings are stored in `reservations.txt` in the working directory using pipe-delimited lines:

```text
<roomNumber>|<nights>|<total>|<guestName>
```

## Currency

Amounts are displayed in `Rs` (for example, `Rs 50000.00` or `Rs 130000.00` per night).
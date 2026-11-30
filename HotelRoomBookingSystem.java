import java.util.ArrayList;
import java.util.Scanner;

class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerNight;
    private boolean booked;

    public Room(int roomNumber, String roomType, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.booked = false;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
}

class Booking {
    private int bookingId;
    private Room room;
    private String customerName;
    private String phoneNumber;
    private int nights;

    public Booking(int bookingId, Room room, String customerName, String phoneNumber, int nights) {
        this.bookingId = bookingId;
        this.room = room;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.nights = nights;
    }

    public int getBookingId() { return bookingId; }
    public Room getRoom() { return room; }
    public double getTotalCharge() { return room.getPricePerNight() * nights; }

    public void display() {
        System.out.println("Booking ID: " + bookingId
                + " | Room: " + room.getRoomNumber()
                + " (" + room.getRoomType() + ")"
                + " | Customer: " + customerName
                + " | Phone: " + phoneNumber
                + " | Nights: " + nights
                + " | Total: Rs. " + String.format("%.2f", getTotalCharge()));
    }
}

public class HotelRoomBookingSystem {
    private static final Scanner input = new Scanner(System.in);
    private static final ArrayList<Room> rooms = new ArrayList<Room>();
    private static final ArrayList<Booking> bookings = new ArrayList<Booking>();
    private static int nextBookingId = 1001;

    public static void main(String[] args) {
        addRooms();
        System.out.println("=================================");
        System.out.println("   HOTEL ROOM BOOKING SYSTEM");
        System.out.println("=================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInteger("Choose an option: ");
            switch (choice) {
                case 1: displayAvailableRooms(); break;
                case 2: bookRoom(); break;
                case 3: displayBookings(); break;
                case 4: cancelBooking(); break;
                case 5: running = false; System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Please choose a number from 1 to 5.");
            }
        }
        input.close();
    }

    private static void addRooms() {
        rooms.add(new Room(101, "Single", 2500.00));
        rooms.add(new Room(102, "Single", 2500.00));
        rooms.add(new Room(201, "Double", 4000.00));
        rooms.add(new Room(202, "Double", 4000.00));
        rooms.add(new Room(301, "Suite", 6500.00));
    }

    private static void showMenu() {
        System.out.println("\n1. Display available rooms");
        System.out.println("2. Book a room");
        System.out.println("3. View bookings and charges");
        System.out.println("4. Cancel a booking");
        System.out.println("5. Exit");
    }

    private static void displayAvailableRooms() {
        System.out.println("\nAvailable rooms:");
        boolean found = false;
        for (Room room : rooms) {
            if (!room.isBooked()) {
                System.out.println("Room " + room.getRoomNumber() + " | " + room.getRoomType()
                        + " | Rs. " + String.format("%.2f", room.getPricePerNight()) + " per night");
                found = true;
            }
        }
        if (!found) System.out.println("No rooms are currently available.");
    }

    private static void bookRoom() {
        displayAvailableRooms();
        int roomNumber = readInteger("Enter the room number to book (0 to return): ");
        if (roomNumber == 0) return;

        Room selectedRoom = findRoom(roomNumber);
        if (selectedRoom == null || selectedRoom.isBooked()) {
            System.out.println("That room is not available.");
            return;
        }

        String name = readNonEmptyText("Customer name: ");
        String phone = readNonEmptyText("Phone number: ");
        int nights = readPositiveInteger("Number of nights: ");
        Booking booking = new Booking(nextBookingId, selectedRoom, name, phone, nights);
        nextBookingId++;
        bookings.add(booking);
        selectedRoom.setBooked(true);
        System.out.println("Room booked successfully.");
        booking.display();
    }

    private static void displayBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nThere are no current bookings.");
            return;
        }
        System.out.println("\nCurrent bookings:");
        for (Booking booking : bookings) booking.display();
    }

    private static void cancelBooking() {
        if (bookings.isEmpty()) {
            System.out.println("There are no bookings to cancel.");
            return;
        }
        int id = readInteger("Enter booking ID to cancel (0 to return): ");
        if (id == 0) return;
        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);
            if (booking.getBookingId() == id) {
                booking.getRoom().setBooked(false);
                bookings.remove(i);
                System.out.println("Booking cancelled. Room " + booking.getRoom().getRoomNumber() + " is available again.");
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }

    private static Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) return room;
        }
        return null;
    }

    private static int readInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static int readPositiveInteger(String prompt) {
        while (true) {
            int value = readInteger(prompt);
            if (value > 0) return value;
            System.out.println("Enter a number greater than zero.");
        }
    }

    private static String readNonEmptyText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
}

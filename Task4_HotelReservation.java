import java.util.*;

class Room {
    int roomNumber;
    String type;
    boolean booked;

    Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.booked = false;
    }
}

public class Task4_HotelReservation {
    static ArrayList<Room> rooms = new ArrayList<>();

    public static void main(String[] args) {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. View Rooms  2. Book Room  3. Cancel Booking  4. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("🏨 Available Rooms:");
                    for (Room r : rooms) {
                        System.out.println("Room " + r.roomNumber + " (" + r.type + ") - " + (r.booked ? "Booked" : "Available"));
                    }
                    break;
                case 2:
                    System.out.print("Enter room number to book: ");
                    int book = sc.nextInt();
                    for (Room r : rooms) {
                        if (r.roomNumber == book && !r.booked) {
                            r.booked = true;
                            System.out.println("Room " + r.roomNumber + " booked successfully!");
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int cancel = sc.nextInt();
                    for (Room r : rooms) {
                        if (r.roomNumber == cancel && r.booked) {
                            r.booked = false;
                            System.out.println("Booking cancelled for room " + r.roomNumber);
                        }
                    }
                    break;
                case 4:
                    sc.close();
                    System.exit(0);
            }
        }
    }
}
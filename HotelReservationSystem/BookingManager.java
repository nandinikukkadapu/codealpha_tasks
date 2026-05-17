import java.util.ArrayList;
import java.io.*;

public class BookingManager {

    private ArrayList<Room> rooms;

    public BookingManager() {

        rooms = new ArrayList<>();

        // Add Rooms
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    // View Rooms
    public String viewRooms() {

        StringBuilder data = new StringBuilder();

        for (Room r : rooms) {

            data.append("Room: ")
                .append(r.getRoomNumber())
                .append(" | Category: ")
                .append(r.getCategory())
                .append(" | Status: ");

            if (r.isBooked()) {

                data.append("Booked");
            }

            else {

                data.append("Available");
            }

            data.append("\n");
        }

        return data.toString();
    }

    // Book Room
    public String bookRoom(int roomNo) {

        for (Room r : rooms) {

            if (r.getRoomNumber() == roomNo) {

                if (!r.isBooked()) {

                    r.bookRoom();

                    saveBooking(roomNo);

                    return "Payment Successful!\nRoom Booked Successfully.";
                }

                else {

                    return "Room Already Booked!";
                }
            }
        }

        return "Room Not Found!";
    }

    // Cancel Booking
    public String cancelRoom(int roomNo) {

        for (Room r : rooms) {

            if (r.getRoomNumber() == roomNo) {

                if (r.isBooked()) {

                    r.cancelBooking();

                    return "Booking Cancelled Successfully.";
                }

                else {

                    return "Room is not booked.";
                }
            }
        }

        return "Room Not Found!";
    }

    // Save Booking Using File I/O
    public void saveBooking(int roomNo) {

        try {

            FileWriter writer = new FileWriter("bookings.txt", true);

            writer.write("Booked Room: " + roomNo + "\n");

            writer.close();
        }

        catch (Exception e) {

            System.out.println(e);
        }
    }
}
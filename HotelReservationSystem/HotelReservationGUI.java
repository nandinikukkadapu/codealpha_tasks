import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HotelReservationGUI extends JFrame implements ActionListener {

    JTextArea outputArea;

    JTextField roomField;

    JButton viewButton, bookButton, cancelButton;

    BookingManager manager;

    public HotelReservationGUI() {

        manager = new BookingManager();

        // Frame
        setTitle("Hotel Reservation System");
        setSize(600, 500);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Components
        roomField = new JTextField(10);

        viewButton = new JButton("View Rooms");
        bookButton = new JButton("Book Room");
        cancelButton = new JButton("Cancel Booking");

        outputArea = new JTextArea(20, 45);
        outputArea.setEditable(false);

        // Add Components
        add(new JLabel("Enter Room Number:"));
        add(roomField);

        add(viewButton);
        add(bookButton);
        add(cancelButton);

        add(new JScrollPane(outputArea));

        // Actions
        viewButton.addActionListener(this);
        bookButton.addActionListener(this);
        cancelButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // View Rooms
        if (e.getSource() == viewButton) {

            outputArea.setText(manager.viewRooms());
        }

        // Book Room
        if (e.getSource() == bookButton) {

            int roomNo = Integer.parseInt(roomField.getText());

            outputArea.setText(manager.bookRoom(roomNo));
        }

        // Cancel Booking
        if (e.getSource() == cancelButton) {

            int roomNo = Integer.parseInt(roomField.getText());

            outputArea.setText(manager.cancelRoom(roomNo));
        }
    }

    // Main Method
    public static void main(String[] args) {

        new HotelReservationGUI();
    }
}
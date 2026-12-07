package carwash;
import javax.swing.*;
import java.awt.*;

public class BookingGUI extends JFrame {

    public BookingGUI() {

        setTitle("Car Wash Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("CAR WASH MANAGEMENT SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel content = new JPanel(new GridLayout(1, 2, 15, 0));

        JPanel bookingPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        bookingPanel.setBorder(BorderFactory.createTitledBorder("Booking Management"));

        bookingPanel.add(new JLabel("Booking ID:"));
        bookingPanel.add(new JTextField());

        bookingPanel.add(new JLabel("Customer:"));
        bookingPanel.add(new JTextField());

        bookingPanel.add(new JLabel("Vehicle:"));
        bookingPanel.add(new JTextField());

        bookingPanel.add(new JLabel("Service:"));
        bookingPanel.add(new JComboBox<>(new String[]{"Basic Wash", "Full Wash", "Premium Wash"}));

        bookingPanel.add(new JLabel("Appointment:"));
        bookingPanel.add(new JTextField());

        bookingPanel.add(new JLabel("Status:"));
        bookingPanel.add(new JComboBox<>(new String[]{"Waiting", "Confirmed", "Cancelled"}));

        bookingPanel.add(new JButton("Create Booking"));
        bookingPanel.add(new JButton("Cancel Booking"));

        JPanel orderPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        orderPanel.setBorder(BorderFactory.createTitledBorder("Order Details"));

        orderPanel.add(new JLabel("Order ID:"));
        orderPanel.add(new JTextField());

        orderPanel.add(new JLabel("Booking ID:"));
        orderPanel.add(new JTextField());

        orderPanel.add(new JLabel("Employee:"));
        orderPanel.add(new JTextField());

        orderPanel.add(new JLabel("Total Cost:"));
        orderPanel.add(new JTextField());

        orderPanel.add(new JButton("Calculate Cost"));
        orderPanel.add(new JButton("Save Order"));

        orderPanel.add(new JButton("Display Details"));

        content.add(bookingPanel);
        content.add(orderPanel);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BookingGUI().setVisible(true);
        });
    }
}



import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HotelUI extends JFrame {

    JTextField nameField;
    JTextField roomField;
    JTextField daysField;

    JComboBox<String> roomTypeBox;

    JTextArea outputArea;

    JButton bookButton;
    JButton clearButton;

    public HotelUI() {

        setTitle("Hotel Booking System");
        setSize(550, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Hotel Booking System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Customer Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Room Number:"));
        roomField = new JTextField();
        panel.add(roomField);

        panel.add(new JLabel("Number of Days:"));
        daysField = new JTextField();
        panel.add(daysField);

        panel.add(new JLabel("Room Type:"));

        String[] roomTypes = {
                "Standard",
                "Deluxe",
                "Suite"
        };

        roomTypeBox = new JComboBox<>(roomTypes);
        panel.add(roomTypeBox);

        bookButton = new JButton("Book Room");
        clearButton = new JButton("Clear");

        panel.add(bookButton);
        panel.add(clearButton);

        add(panel, BorderLayout.CENTER);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Booking Details"));

        add(scrollPane, BorderLayout.SOUTH);

        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String customerName = nameField.getText();
                    int roomNumber = Integer.parseInt(roomField.getText());
                    int days = Integer.parseInt(daysField.getText());
                    String roomType = roomTypeBox.getSelectedItem().toString();

                    int pricePerDay = 0;

                    if (roomType.equals("Standard")) {
                        pricePerDay = 1000;
                    }
                    else if (roomType.equals("Deluxe")) {
                        pricePerDay = 2000;
                    }
                    else {
                        pricePerDay = 3500;
                    }

                    int total = pricePerDay * days;

                    outputArea.append("Customer Name : " + customerName + "\n");
                    outputArea.append("Room Number : " + roomNumber + "\n");
                    outputArea.append("Room Type : " + roomType + "\n");
                    outputArea.append("Days : " + days + "\n");
                    outputArea.append("Total Amount : Rs." + total + "\n");
                    outputArea.append("-----------------------------------\n");

                    JOptionPane.showMessageDialog(null, "Room Booked Successfully");

                }
                catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Please Enter Valid Details");
                }
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                nameField.setText("");
                roomField.setText("");
                daysField.setText("");
                roomTypeBox.setSelectedIndex(0);
            }
        });
    }

    public static void main(String[] args) {

        HotelUI ui = new HotelUI();
        ui.setVisible(true);
    }
}



package gui;

import models.User;
import models.Car;
import models.Rental;
import services.UserService;
import services.CarService;
import services.RentalService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class CustomerDashboard extends JFrame {
    private User currentUser;
    private UserService userService;
    private CarService carService;
    private RentalService rentalService;
    private JTabbedPane tabbedPane;
    private JLabel balanceLabel;

    public CustomerDashboard(User user) {
        this.currentUser = user;
        this.userService = new UserService();
        this.carService = new CarService();
        this.rentalService = new RentalService();

        setTitle("Car Rental System - Customer Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        // Top panel with user info and balance
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(0, 120, 215));
        topPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Welcome, " + currentUser.getUsername());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        topPanel.add(titleLabel, gbc);

        balanceLabel = new JLabel("Balance: $" + String.format("%.2f", currentUser.getBalance()));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        balanceLabel.setForeground(Color.WHITE);
        gbc.gridx = 1;
        topPanel.add(balanceLabel, gbc);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Tabbed pane for different functionalities
        tabbedPane = new JTabbedPane();
        tabbedPane.add("Available Cars", createAvailableCarsPanel());
        tabbedPane.add("My Rentals", createMyRentalsPanel());
        tabbedPane.add("Add Money", createAddMoneyPanel());

        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        // Bottom panel with logout button
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 240, 240));
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(200, 0, 0));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 12));
        logoutButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });
        bottomPanel.add(logoutButton);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JPanel createAvailableCarsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Create table
        String[] columnNames = {"ID", "Model", "Price", "Action"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load available cars
        refreshAvailableCarsTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        JButton rentButton = new JButton("Rent Selected Car");
        rentButton.setBackground(new Color(0, 150, 0));
        rentButton.setForeground(Color.WHITE);
        rentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(panel, "Please select a car", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int carId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                Car car = carService.getCarById(carId);

                if (currentUser.getBalance() < car.getRentPrice()) {
                    JOptionPane.showMessageDialog(panel, "Insufficient balance!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (rentalService.rentCar(currentUser.getId(), carId)) {
                    JOptionPane.showMessageDialog(panel, "Car rented successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    currentUser.setBalance(currentUser.getBalance() - car.getRentPrice());
                    updateBalance();
                    refreshAvailableCarsTable(tableModel);
                } else {
                    JOptionPane.showMessageDialog(panel, "Failed to rent car", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        buttonPanel.add(rentButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshAvailableCarsTable(tableModel));
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createMyRentalsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Create table
        String[] columnNames = {"Rental ID", "Car Model", "Price", "Status", "Action"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load user rentals
        refreshRentalsTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        JButton returnButton = new JButton("Return Selected Car");
        returnButton.setBackground(new Color(200, 100, 0));
        returnButton.setForeground(Color.WHITE);
        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(panel, "Please select a rental", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int rentalId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                String status = tableModel.getValueAt(selectedRow, 3).toString();

                if (status.equals("Returned")) {
                    JOptionPane.showMessageDialog(panel, "This car is already returned", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (rentalService.returnCar(rentalId)) {
                    JOptionPane.showMessageDialog(panel, "Car returned successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    refreshRentalsTable(tableModel);
                } else {
                    JOptionPane.showMessageDialog(panel, "Failed to return car", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        buttonPanel.add(returnButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshRentalsTable(tableModel));
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createAddMoneyPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel amountLabel = new JLabel("Amount to Add ($):");
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(amountLabel, gbc);

        JFormattedTextField amountField = new JFormattedTextField();
        amountField.setColumns(15);
        gbc.gridx = 1;
        panel.add(amountField, gbc);

        JButton addButton = new JButton("Add Money");
        addButton.setBackground(new Color(0, 150, 0));
        addButton.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double amount = Double.parseDouble(amountField.getText());
                    if (amount <= 0) {
                        JOptionPane.showMessageDialog(panel, "Amount must be greater than 0", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (userService.addMoney(currentUser.getId(), amount)) {
                        currentUser.setBalance(currentUser.getBalance() + amount);
                        updateBalance();
                        JOptionPane.showMessageDialog(panel, "Money added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        amountField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(panel, "Failed to add money", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "Please enter a valid amount", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        panel.add(addButton, gbc);

        return panel;
    }

    private void refreshAvailableCarsTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Car> cars = carService.getAvailableCars();
        for (Car car : cars) {
            tableModel.addRow(new Object[]{
                    car.getId(),
                    car.getModel(),
                    "$" + String.format("%.2f", car.getRentPrice()),
                    "Rent"
            });
        }
    }

    private void refreshRentalsTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Rental> rentals = rentalService.getUserRentals(currentUser.getId());
        for (Rental rental : rentals) {
            String carModel = rentalService.getCarModel(rental.getCarId());
            double carPrice = rentalService.getCarPrice(rental.getCarId());
            String status = rental.isReturned() ? "Returned" : "Not Returned";
            tableModel.addRow(new Object[]{
                    rental.getRentalId(),
                    carModel,
                    "$" + String.format("%.2f", carPrice),
                    status,
                    "Return"
            });
        }
    }

    private void updateBalance() {
        balanceLabel.setText("Balance: $" + String.format("%.2f", currentUser.getBalance()));
    }
}

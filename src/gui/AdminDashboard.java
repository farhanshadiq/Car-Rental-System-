package gui;

import models.User;
import models.Car;
import models.Rental;
import services.CarService;
import services.RentalService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AdminDashboard extends JFrame {
    private User currentUser;
    private CarService carService;
    private RentalService rentalService;
    private JTabbedPane tabbedPane;

    public AdminDashboard(User user) {
        this.currentUser = user;
        this.carService = new CarService();
        this.rentalService = new RentalService();

        setTitle("Car Rental System - Admin Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        // Top panel with admin info
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(200, 0, 0));
        topPanel.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Admin Panel - Welcome, " + currentUser.getUsername());
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(titleLabel, BorderLayout.WEST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Tabbed pane for different functionalities
        tabbedPane = new JTabbedPane();
        tabbedPane.add("Manage Cars", createManageCarsPanel());
        tabbedPane.add("View All Rentals", createViewRentalsPanel());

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

    private JPanel createManageCarsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Create table
        String[] columnNames = {"ID", "Model", "Price", "Available"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load cars
        refreshCarsTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        
        JButton addCarButton = new JButton("Add Car");
        addCarButton.setBackground(new Color(0, 150, 0));
        addCarButton.setForeground(Color.WHITE);
        addCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddCarDialog(tableModel);
            }
        });
        buttonPanel.add(addCarButton);

        JButton updateCarButton = new JButton("Update Car");
        updateCarButton.setBackground(new Color(0, 120, 215));
        updateCarButton.setForeground(Color.WHITE);
        updateCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(panel, "Please select a car", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int carId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                showUpdateCarDialog(carId, tableModel);
            }
        });
        buttonPanel.add(updateCarButton);

        JButton removeCarButton = new JButton("Remove Car");
        removeCarButton.setBackground(new Color(200, 0, 0));
        removeCarButton.setForeground(Color.WHITE);
        removeCarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(panel, "Please select a car", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int carId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
                if (carService.removeCar(carId)) {
                    JOptionPane.showMessageDialog(panel, "Car removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    refreshCarsTable(tableModel);
                } else {
                    JOptionPane.showMessageDialog(panel, "Cannot remove car that is currently rented", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        buttonPanel.add(removeCarButton);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshCarsTable(tableModel));
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createViewRentalsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Create table
        String[] columnNames = {"Rental ID", "User", "Car Model", "Car Price", "Status", "Rental Date"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load rentals
        refreshRentalsTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshRentalsTable(tableModel));
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void showAddCarDialog(DefaultTableModel tableModel) {
        JDialog dialog = new JDialog(this, "Add New Car", true);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel modelLabel = new JLabel("Car Model:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(modelLabel, gbc);

        JTextField modelField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(modelField, gbc);

        JLabel priceLabel = new JLabel("Rent Price ($):");
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(priceLabel, gbc);

        JFormattedTextField priceField = new JFormattedTextField();
        priceField.setColumns(15);
        gbc.gridx = 1;
        panel.add(priceField, gbc);

        JButton confirmButton = new JButton("Add");
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String model = modelField.getText().trim();
                    double price = Double.parseDouble(priceField.getText());

                    if (model.isEmpty()) {
                        JOptionPane.showMessageDialog(dialog, "Please enter car model", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (price <= 0) {
                        JOptionPane.showMessageDialog(dialog, "Price must be greater than 0", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (carService.addCar(model, price)) {
                        JOptionPane.showMessageDialog(dialog, "Car added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        refreshCarsTable(tableModel);
                        dialog.dispose();
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Failed to add car", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a valid price", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(confirmButton, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showUpdateCarDialog(int carId, DefaultTableModel tableModel) {
        Car car = carService.getCarById(carId);
        if (car == null) {
            JOptionPane.showMessageDialog(this, "Car not found", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JDialog dialog = new JDialog(this, "Update Car", true);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel modelLabel = new JLabel("Car Model:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(modelLabel, gbc);

        JTextField modelField = new JTextField(15);
        modelField.setText(car.getModel());
        gbc.gridx = 1;
        panel.add(modelField, gbc);

        JLabel priceLabel = new JLabel("Rent Price ($):");
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(priceLabel, gbc);

        JFormattedTextField priceField = new JFormattedTextField();
        priceField.setColumns(15);
        priceField.setValue(car.getRentPrice());
        gbc.gridx = 1;
        panel.add(priceField, gbc);

        JButton confirmButton = new JButton("Update");
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String model = modelField.getText().trim();
                    double price = Double.parseDouble(priceField.getText());

                    if (model.isEmpty()) {
                        JOptionPane.showMessageDialog(dialog, "Please enter car model", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (price <= 0) {
                        JOptionPane.showMessageDialog(dialog, "Price must be greater than 0", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (carService.updateCar(carId, model, price)) {
                        JOptionPane.showMessageDialog(dialog, "Car updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        refreshCarsTable(tableModel);
                        dialog.dispose();
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Failed to update car", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Please enter a valid price", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(confirmButton, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void refreshCarsTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Car> cars = carService.getAllCars();
        for (Car car : cars) {
            tableModel.addRow(new Object[]{
                    car.getId(),
                    car.getModel(),
                    "$" + String.format("%.2f", car.getRentPrice()),
                    car.isAvailable() ? "Yes" : "No"
            });
        }
    }

    private void refreshRentalsTable(DefaultTableModel tableModel) {
        tableModel.setRowCount(0);
        List<Rental> rentals = rentalService.getAllRentals();
        for (Rental rental : rentals) {
            String userName = rentalService.getUserName(rental.getUserId());
            String carModel = rentalService.getCarModel(rental.getCarId());
            double carPrice = rentalService.getCarPrice(rental.getCarId());
            String status = rental.isReturned() ? "Returned" : "Not Returned";
            String rentalDate = rental.getRentalDate() != null ? rental.getRentalDate().toString() : "N/A";
            tableModel.addRow(new Object[]{
                    rental.getRentalId(),
                    userName,
                    carModel,
                    "$" + String.format("%.2f", carPrice),
                    status,
                    rentalDate
            });
        }
    }
}

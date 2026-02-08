package services;

import models.Rental;
import models.Car;
import models.User;
import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private Connection connection;
    private UserService userService;
    private CarService carService;

    public RentalService() {
        this.connection = DatabaseConnection.getConnection();
        this.userService = new UserService();
        this.carService = new CarService();
    }

    // Rent a car
    public boolean rentCar(int userId, int carId) {
        try {
            // Check if car is available
            if (!carService.isCarAvailable(carId)) {
                System.out.println("Car is not available");
                return false;
            }

            // Get car price
            Car car = carService.getCarById(carId);
            if (car == null) {
                System.out.println("Car not found");
                return false;
            }

            // Check user balance
            User user = userService.getUserById(userId);
            if (user == null) {
                System.out.println("User not found");
                return false;
            }

            if (user.getBalance() < car.getRentPrice()) {
                System.out.println("Insufficient balance");
                return false;
            }

            // Begin transaction
            connection.setAutoCommit(false);

            try {
                // Deduct balance
                userService.deductMoney(userId, car.getRentPrice());

                // Mark car as unavailable
                carService.updateCarAvailability(carId, false);

                // Create rental record
                String query = "INSERT INTO rentals (user_id, car_id, returned) VALUES (?, ?, 0)";
                PreparedStatement stmt = connection.prepareStatement(query);
                stmt.setInt(1, userId);
                stmt.setInt(2, carId);
                int result = stmt.executeUpdate();
                stmt.close();

                // Commit transaction
                connection.commit();
                connection.setAutoCommit(true);

                return result > 0;
            } catch (SQLException e) {
                connection.rollback();
                connection.setAutoCommit(true);
                System.out.println("Error during rental transaction: " + e.getMessage());
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Error renting car: " + e.getMessage());
            return false;
        }
    }

    // Return a car
    public boolean returnCar(int rentalId) {
        try {
            // Get rental details
            Rental rental = getRentalById(rentalId);
            if (rental == null || rental.isReturned()) {
                System.out.println("Rental not found or already returned");
                return false;
            }

            // Begin transaction
            connection.setAutoCommit(false);

            try {
                // Mark rental as returned
                String query = "UPDATE rentals SET returned = 1 WHERE rental_id = ?";
                PreparedStatement stmt = connection.prepareStatement(query);
                stmt.setInt(1, rentalId);
                int result = stmt.executeUpdate();
                stmt.close();

                // Mark car as available
                carService.updateCarAvailability(rental.getCarId(), true);

                // Commit transaction
                connection.commit();
                connection.setAutoCommit(true);

                return result > 0;
            } catch (SQLException e) {
                connection.rollback();
                connection.setAutoCommit(true);
                System.out.println("Error during return transaction: " + e.getMessage());
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Error returning car: " + e.getMessage());
            return false;
        }
    }

    // Get rental by ID
    public Rental getRentalById(int rentalId) {
        String query = "SELECT * FROM rentals WHERE rental_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, rentalId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("user_id");
                int carId = rs.getInt("car_id");
                boolean returned = rs.getBoolean("returned");
                Timestamp rentalDate = rs.getTimestamp("rental_date");
                return new Rental(rentalId, userId, carId, returned, rentalDate);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching rental: " + e.getMessage());
        }
        return null;
    }

    // Get user's rentals
    public List<Rental> getUserRentals(int userId) {
        List<Rental> rentals = new ArrayList<>();
        String query = "SELECT * FROM rentals WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int rentalId = rs.getInt("rental_id");
                int carId = rs.getInt("car_id");
                boolean returned = rs.getBoolean("returned");
                Timestamp rentalDate = rs.getTimestamp("rental_date");
                rentals.add(new Rental(rentalId, userId, carId, returned, rentalDate));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching user rentals: " + e.getMessage());
        }
        return rentals;
    }

    // Get all rentals (Admin)
    public List<Rental> getAllRentals() {
        List<Rental> rentals = new ArrayList<>();
        String query = "SELECT * FROM rentals";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int rentalId = rs.getInt("rental_id");
                int userId = rs.getInt("user_id");
                int carId = rs.getInt("car_id");
                boolean returned = rs.getBoolean("returned");
                Timestamp rentalDate = rs.getTimestamp("rental_date");
                rentals.add(new Rental(rentalId, userId, carId, returned, rentalDate));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching all rentals: " + e.getMessage());
        }
        return rentals;
    }

    // Get user name by ID
    public String getUserName(int userId) {
        User user = userService.getUserById(userId);
        return user != null ? user.getUsername() : "Unknown";
    }

    // Get car model by ID
    public String getCarModel(int carId) {
        Car car = carService.getCarById(carId);
        return car != null ? car.getModel() : "Unknown";
    }

    // Get car price by ID
    public double getCarPrice(int carId) {
        Car car = carService.getCarById(carId);
        return car != null ? car.getRentPrice() : 0;
    }
}

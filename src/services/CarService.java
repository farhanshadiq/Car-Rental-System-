package services;

import models.Car;
import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarService {
    private Connection connection;

    public CarService() {
        this.connection = DatabaseConnection.getConnection();
    }

    // Get all cars
    public List<Car> getAllCars() {
        List<Car> cars = new ArrayList<>();
        String query = "SELECT * FROM cars";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String model = rs.getString("model");
                double rentPrice = rs.getDouble("rent_price");
                boolean available = rs.getBoolean("available");
                cars.add(new Car(id, model, rentPrice, available));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching cars: " + e.getMessage());
        }
        return cars;
    }

    // Get available cars
    public List<Car> getAvailableCars() {
        List<Car> cars = new ArrayList<>();
        String query = "SELECT * FROM cars WHERE available = 1";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String model = rs.getString("model");
                double rentPrice = rs.getDouble("rent_price");
                boolean available = rs.getBoolean("available");
                cars.add(new Car(id, model, rentPrice, available));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching available cars: " + e.getMessage());
        }
        return cars;
    }

    // Get car by ID
    public Car getCarById(int carId) {
        String query = "SELECT * FROM cars WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, carId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String model = rs.getString("model");
                double rentPrice = rs.getDouble("rent_price");
                boolean available = rs.getBoolean("available");
                return new Car(carId, model, rentPrice, available);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching car: " + e.getMessage());
        }
        return null;
    }

    // Add new car (Admin)
    public boolean addCar(String model, double rentPrice) {
        String query = "INSERT INTO cars (model, rent_price, available) VALUES (?, ?, 1)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, model);
            stmt.setDouble(2, rentPrice);
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error adding car: " + e.getMessage());
            return false;
        }
    }

    // Update car (Admin)
    public boolean updateCar(int carId, String model, double rentPrice) {
        String query = "UPDATE cars SET model = ?, rent_price = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, model);
            stmt.setDouble(2, rentPrice);
            stmt.setInt(3, carId);
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error updating car: " + e.getMessage());
            return false;
        }
    }

    // Remove car (Admin) - only if not rented
    public boolean removeCar(int carId) {
        String query = "DELETE FROM cars WHERE id = ? AND available = 1";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, carId);
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error removing car: " + e.getMessage());
            return false;
        }
    }

    // Update car availability
    public boolean updateCarAvailability(int carId, boolean available) {
        String query = "UPDATE cars SET available = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, available ? 1 : 0);
            stmt.setInt(2, carId);
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Error updating availability: " + e.getMessage());
            return false;
        }
    }

    // Check if car is available
    public boolean isCarAvailable(int carId) {
        String query = "SELECT available FROM cars WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, carId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getBoolean("available");
            }
        } catch (SQLException e) {
            System.out.println("Error checking car availability: " + e.getMessage());
        }
        return false;
    }
}

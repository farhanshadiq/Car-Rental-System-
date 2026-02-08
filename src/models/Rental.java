package models;

import java.sql.Timestamp;

public class Rental {
    private int rentalId;
    private int userId;
    private int carId;
    private boolean returned;
    private Timestamp rentalDate;

    public Rental(int rentalId, int userId, int carId, boolean returned, Timestamp rentalDate) {
        this.rentalId = rentalId;
        this.userId = userId;
        this.carId = carId;
        this.returned = returned;
        this.rentalDate = rentalDate;
    }

    public Rental(int userId, int carId) {
        this.userId = userId;
        this.carId = carId;
        this.returned = false;
    }

    // Getters and Setters
    public int getRentalId() {
        return rentalId;
    }

    public void setRentalId(int rentalId) {
        this.rentalId = rentalId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public Timestamp getRentalDate() {
        return rentalDate;
    }

    public void setRentalDate(Timestamp rentalDate) {
        this.rentalDate = rentalDate;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "rentalId=" + rentalId +
                ", userId=" + userId +
                ", carId=" + carId +
                ", returned=" + returned +
                ", rentalDate=" + rentalDate +
                '}';
    }
}

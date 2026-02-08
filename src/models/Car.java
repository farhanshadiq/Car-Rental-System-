package models;

public class Car {
    private int id;
    private String model;
    private double rentPrice;
    private boolean available;

    public Car(int id, String model, double rentPrice, boolean available) {
        this.id = id;
        this.model = model;
        this.rentPrice = rentPrice;
        this.available = available;
    }

    public Car(String model, double rentPrice) {
        this.model = model;
        this.rentPrice = rentPrice;
        this.available = true;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getRentPrice() {
        return rentPrice;
    }

    public void setRentPrice(double rentPrice) {
        this.rentPrice = rentPrice;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", model='" + model + '\'' +
                ", rentPrice=" + rentPrice +
                ", available=" + available +
                '}';
    }
}

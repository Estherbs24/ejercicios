package org.ies.tierno.pojosexercises.ej2.model;

import java.util.Objects;

public class Vehicle {
    private VehicleType type;
    private String maxSpeed;
    private String color;
    private String plate;

    public Vehicle(VehicleType type, String maxSpeed, String color, String plate) {
        this.type = type;
        this.maxSpeed = maxSpeed;
        this.color = color;
        this.plate = plate;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public String getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(String maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return type == vehicle.type && Objects.equals(maxSpeed, vehicle.maxSpeed) && Objects.equals(color, vehicle.color) && Objects.equals(plate, vehicle.plate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, maxSpeed, color, plate);
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "type=" + type +
                ", maxSpeed='" + maxSpeed + '\'' +
                ", color='" + color + '\'' +
                ", plate='" + plate + '\'' +
                '}';
    }
}

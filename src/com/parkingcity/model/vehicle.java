package com.parkingcity.model;

public class vehicle {

    private int id;
    private String plate;
    private String type;
    private double pricePerHour;

    public vehicle() {}

    public vehicle(int id, String plate, String type, double pricePerHour) {
        this.id = id;
        this.plate = plate;
        this.type = type;
        this.pricePerHour = pricePerHour;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(double pricePerHour) { this.pricePerHour = pricePerHour; }
}

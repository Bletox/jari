package com.example;

import java.time.LocalDate;

public class Vehicle {
    private String plate;
    private String brand;
    private int year;
    private String fuel;
    private int price;
    private boolean climate;
    private LocalDate permission;

    public String getPlate() { return plate; }
    public void setPlate(String plate) { this.plate = plate; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getFuel() { return fuel; }
    public void setFuel(String fuel) { this.fuel = fuel; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public boolean isClimate() { return climate; }
    public void setClimate(boolean climate) { this.climate = climate; }

    public LocalDate getPermission() { return permission; }
    public void setPermission(LocalDate permission) { this.permission = permission; }
}
package org.example.entity;

import java.sql.Date;

public class Phone {
    private int id;
    private String name;
    private String brand;
    private String model;
    private int battery;
    private int Price;
    private Date date;

    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", battery=" + battery +
                ", Price=" + Price +
                ", date='" + date + '\'' +
                '}';
    }


    public Phone() {
    }

    public Phone(int id, String name, String brand, String model, int battery, int price, Date date) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.model = model;
        this.battery = battery;
        Price = price;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getBattery() {
        return battery;
    }

    public void setBattery(int battery) {
        this.battery = battery;
    }

    public int getPrice() {
        return Price;
    }

    public void setPrice(int price) {
        Price = price;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}

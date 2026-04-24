package com.pluralsight;
//
//import java.util.ArrayList;
//
public class Product {
    // initialize variables here
    private String sku = "";
    private String name = "";
    private double price;
    private String department = "";

    //make product constructor
    public Product(String sku, String name, double price, String department){
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.department = department;
    }


    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    //Added override to fix inventory printing issues

    @Override
    public String toString() {
        return sku + " | " + name + " | $" + price + " | " + department;
    }
}

    // Make getters and setters for all variables































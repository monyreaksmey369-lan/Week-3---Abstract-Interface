package com.billing.model;

public abstract class BillableItem {
    private final String name;
    private double basePrice;

    public BillableItem(String name, double basePrice) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Base price must be greater than 0");
        }
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Base price must be greater than 0");
        }
        this.basePrice = basePrice;
    }

    public abstract double calculatePrice();

    public String getDescription() {
        return name + " - $" + calculatePrice();
    }
}

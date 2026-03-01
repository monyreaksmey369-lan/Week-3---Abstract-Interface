package com.billing.model;

public class PhysicalProduct extends BillableItem {

    private double weight;

    public PhysicalProduct(String name, double basePrice, double weight) {
        super(name, basePrice);
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0");
        }
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0");
        }
        this.weight = weight;
    }

    @Override
    public double calculatePrice() {
        double shipping = weight * 2;
        return getBasePrice() + shipping;
    }
}


package com.billing;

import com.billing.model.BillableItem;
import com.billing.model.DigitalProduct;
import com.billing.model.PhysicalProduct;


public class App {
    public static void main(String[] args) {

        BillableItem physical = new PhysicalProduct("Laptop", 1000, 3);
        BillableItem digital = new DigitalProduct("Ebook", 20, 50);

        
    }
}
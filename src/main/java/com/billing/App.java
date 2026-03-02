package com.billing;

import com.billing.model.BillableItem;
import com.billing.model.DigitalProduct;
import com.billing.model.PhysicalProduct;
import com.billing.payment.CreditCardPayment;
import com.billing.payment.PaymentMethod;
import com.billing.service.CheckoutService;

public class App {
    public static void main(String[] args) {

        BillableItem physical = new PhysicalProduct("Laptop", 1000, 3);
        BillableItem digital = new DigitalProduct("Ebook", 20, 50);

        PaymentMethod payment = new CreditCardPayment("1234-5678");

        CheckoutService service = new CheckoutService();

        System.out.println(physical.getDescription());
        System.out.println("Payment success: " + service.checkout(physical, payment));

        System.out.println(digital.getDescription());
        System.out.println("Payment success: " + service.checkout(digital, payment));
        
    }
}
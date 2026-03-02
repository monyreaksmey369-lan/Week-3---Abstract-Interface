package com.billing.payment;

public class QRCodePayment implements PaymentMethod {

    @Override
    public String getPaymentType() {
        // TODO Auto-generated method stub
        return "QR_CODE";
    }

    @Override
    public boolean pay(double amount) {
        // TODO Auto-generated method stub
        return amount >= 1;
    }
    
}

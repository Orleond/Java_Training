package com.training.composition;

public class PhoneRunner {
    public static void main(String[] args) {
        Phone phone = new Phone(100);
        phone.use(25);
        phone.showCharge();
    }
}

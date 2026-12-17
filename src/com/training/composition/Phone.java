package com.training.composition;

public class Phone {
    private Battery battery;

    public Phone(int capacity) {
        this.battery = new Battery(capacity);
    }

    public void use(int amount) {
        this.battery.consume(amount);
    }

    public void showCharge() {
        System.out.println("Текущий заряд батареи: " + this.battery.getCharge() + "%");
    }
}

package com.training.composition;

public class Battery {
    private int capacity;
    private int charge;

    public Battery(int capacity) {
        this.capacity = capacity;
        this.charge = 100;
    }

    public int getCharge() {
        return charge;
    }

    public void consume(int amount) {
        if (this.charge - amount <= 0) {
            this.charge = 0;
            return;
        }
        this.charge = this.charge - amount;
    }
}

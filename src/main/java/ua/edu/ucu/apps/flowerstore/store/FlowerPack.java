package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;

/** A pack of several flowers of one kind. */
public class FlowerPack {

    private final Flower flower;
    private final int quantity;

    public FlowerPack(Flower flower, int quantity) {
        if (flower == null) throw new IllegalArgumentException("flower cannot be null");
        if (quantity < 0) throw new IllegalArgumentException("quantity cannot be negative");
        this.flower = new Flower(flower);
        this.quantity = quantity;
    }

    public Flower getFlower() {
        return new Flower(flower);
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return flower.getPrice() * quantity;
    }
}

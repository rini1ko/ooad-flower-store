package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator that keeps the wrapped item for concrete decorators.
 */
public abstract class ItemDecorator implements Item {

    protected final Item item;

    protected ItemDecorator(Item item) {
        if (item == null) throw new IllegalArgumentException("item cannot be null");
        this.item = item;
    }
}

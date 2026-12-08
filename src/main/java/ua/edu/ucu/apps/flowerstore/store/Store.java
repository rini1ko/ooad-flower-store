package ua.edu.ucu.apps.flowerstore.store;

import java.util.List;
import java.util.ArrayList;
import ua.edu.ucu.apps.flowerstore.flower.Flower;

public class Store {

    private final List<Flower> flowers = new ArrayList<>();

    public void add(Flower flower) {
        if (flower == null) throw new IllegalArgumentException("flower cannot be null");
        flowers.add(new Flower(flower));
    }

    public List<Flower> search(FlowerSpec spec) {
        if (spec == null) throw new IllegalArgumentException("spec cannot be null");
        return flowers.stream().filter(spec::matches).map(Flower::new).toList();
    }
}

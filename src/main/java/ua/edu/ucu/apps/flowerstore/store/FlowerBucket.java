package ua.edu.ucu.apps.flowerstore.store;

import java.util.List;
import java.util.ArrayList;

/**
 * A bucket containing flower packs.
 */
public class FlowerBucket implements Item {

    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        if (pack == null) throw new IllegalArgumentException("pack cannot be null");
        packs.add(pack);
    }

    public List<FlowerPack> getPacks() {
        return List.copyOf(packs);
    }

    @Override
    public double getPrice() {
        return packs.stream().mapToDouble(FlowerPack::getPrice).sum();
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
